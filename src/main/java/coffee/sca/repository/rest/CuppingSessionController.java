package coffee.sca.repository.rest;

import coffee.sca.repository.dtos.CuppingSessionDto;
import coffee.sca.repository.dtos.CuppingSessionIdsDto;
import coffee.sca.repository.services.CuppingSessionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author jaguilar
 */
@RestController
@RequestMapping("/api")
public class CuppingSessionController {
    
    private static Logger LOGGER = LoggerFactory.getLogger(CuppingSessionController.class);
    CuppingSessionService cuppingSessionService;
    private final static String AUTHORIZATION_HEADER = "Authorization";

    public CuppingSessionController(CuppingSessionService cuppingSessionService) {
        this.cuppingSessionService = cuppingSessionService;
    }
    

    @PostMapping(value="/cupping_session")
    @Operation(
            description = "Upload the full information of a Tasting Session",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description="Full JSON description of the Tasting Session. See Schemas section for details of the expected attributes.",
                    required = true
            )
        )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successful operation"),
        @ApiResponse(responseCode = "422", description = "Required information was missing",
                headers = {@Header(name = "Error", description = "Details of the error")})
    })
    public ResponseEntity<CuppingSessionIdsDto> uploadTastingSession(
            @RequestBody CuppingSessionDto tastingSession, 
            HttpServletRequest request) {
        LOGGER.debug("POST /cupping_session");
        try {
            CuppingSessionIdsDto idsDto = cuppingSessionService.create(tastingSession);
            return ResponseEntity.ok(idsDto);
        }
        catch(Exception ex) {
            LOGGER.error("ERROR POSTing cupping session", ex);
            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY)
                    .header("ERROR", ex.getMessage())
                    .build();
        }
    }
}
