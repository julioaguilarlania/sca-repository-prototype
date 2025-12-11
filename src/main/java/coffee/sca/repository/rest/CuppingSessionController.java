package coffee.sca.repository.rest;

import coffee.sca.repository.daos.JsonBody_SessionDao;
import coffee.sca.repository.dtos.CuppingSessionDto;
import coffee.sca.repository.dtos.CuppingSessionIdsDto;
import coffee.sca.repository.entities.JsonBody_Session;
import coffee.sca.repository.services.CuppingSessionService;
import coffee.sca.repository.services.OperationResult;
import coffee.sca.repository.services.SessionExcelGenerator;
import coffee.sca.repository.spring.AuthenticationInterceptor;
import coffee.sca.repository.spring.DuplicateSessionValidationArgumentResolver;
import coffee.sca.repository.spring.NonDuplicateSession;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.dao.DataAccessException;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.ResponseEntity.BodyBuilder;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody; // Superseeded
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author jaguilar
 */
@RestController
@RequestMapping("/api")
public class CuppingSessionController {

    private static final Logger LOGGER = LoggerFactory.getLogger(CuppingSessionController.class);
    ApplicationContext appContext;
    CuppingSessionService cuppingSessionService;
    SessionExcelGenerator sessionExcelGenerator;
    //private final static String AUTHORIZATION_HEADER = "Authorization";
    private final static int HEADER_LIMIT = 8100;

    public CuppingSessionController(ApplicationContext appContext, CuppingSessionService cuppingSessionService, SessionExcelGenerator sessionExcelGenerator) {
        this.appContext = appContext;
        this.cuppingSessionService = cuppingSessionService;
        this.sessionExcelGenerator = sessionExcelGenerator;
    }

    @PostMapping(value = "/cupping_session")
    @Operation(
            description = "Upload the full information of a Tasting Session",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Full JSON description of the Tasting Session. See Schemas section for details of the expected attributes.",
                    required = true
            )
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successful operation",
                headers = {
                    @Header(name = "WARNINGS", description = "Unrecognized attributes are ignored and detailed")}),
        @ApiResponse(responseCode = "422", description = "Required information was missing",
                headers = {
                    @Header(name = "ERROR", description = "Details of the error")})
    })
    public ResponseEntity<CuppingSessionIdsDto> uploadTastingSession(
            @NonDuplicateSession CuppingSessionDto tastingSession,
            HttpServletRequest request) {
        LOGGER.debug("POST /cupping_session");
        try {
            String userUid = String.valueOf((UUID) request.getAttribute(AuthenticationInterceptor.UID_ATTRIBUTE));
            String appName = (String) request.getAttribute(AuthenticationInterceptor.APP_ATTRIBUTE);
            if (!StringUtils.hasText(appName)) {
                LOGGER.warn("Session submitted by non App user. UID: {}", userUid);
                throw new IllegalAccessException("Session submitted by non App user.");
            }
            LOGGER.debug("App: {}", appName);
            boolean isDuplicate = (tastingSession == null);
            if (isDuplicate) {
                LOGGER.warn("Duplicate session from user {}", userUid);
                return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY)
                        .header("ERROR", "Cupping session is a duplicate of a previously uploaded session.")
                        .build();
            }
            tastingSession.setProviderId(appName);
            OperationResult<CuppingSessionIdsDto> result = cuppingSessionService.create(tastingSession);

            postHandleSessionIfNecessary(request, result);

            BodyBuilder respBuilder = ResponseEntity.ok();
            if (result.getWarnings() != null) {
                String warnings = result.getWarnings()
                        .stream()
                        .collect(Collectors.joining(";"));
                if (warnings.length() > HEADER_LIMIT) {
                    warnings = warnings.substring(0, HEADER_LIMIT);
                }
                respBuilder = respBuilder.header("WARNINGS", warnings);
            }
            return respBuilder.body(result.getResult());
        } catch (Exception ex) {
            LOGGER.error("ERROR POSTing cupping session", ex);
            if (ex instanceof DataAccessException) {
                String errorMessage = "Internal error. Cause has been registered for analysis and correction.";
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .header("ERROR", errorMessage)
                        .build();
            }
            String errorMessage = ex.getMessage();
            if (errorMessage == null) {
                LOGGER.error("Exception with no message: {}", ex.getClass().getCanonicalName());
            } else {
                errorMessage = errorMessage.replaceAll("[\\r\\n]+", "");
            }
            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY)
                    .header("ERROR", errorMessage)
                    .build();
        }
    }

    private void postHandleSessionIfNecessary(HttpServletRequest request, OperationResult<CuppingSessionIdsDto> result) {
        Long savedSessionId = (Long) request.getAttribute(DuplicateSessionValidationArgumentResolver.SAVED_JSON_ID);
        if (savedSessionId != null) {
            JsonBody_SessionDao jsonSessionDao = appContext.getBean(JsonBody_SessionDao.class);
            if (jsonSessionDao != null) {
                Optional<JsonBody_Session> jsonSession = jsonSessionDao.findById(savedSessionId);
                if (jsonSession.isPresent() ){
                    jsonSession.get().setUidSession(result.getResult().getUid());
                    jsonSessionDao.save(jsonSession.get());
                }
                else {
                    LOGGER.warn("Saved session id found but the session is not there");
                }
            }
            else {
                LOGGER.warn("Saved session id found but no DAO to update");
            }
        }

    }

    @GetMapping("/assessments")
    public void getAssessmentsByTimePeriod(
            @RequestParam("startDate")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam("endDate")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end,
            HttpServletResponse response
    ) {
        sessionExcelGenerator.generateSessionExcel(start, end, response);
    }
}
