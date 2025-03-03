package coffee.sca.repository.rest;

import coffee.sca.repository.daos.OperationLogDao;
import coffee.sca.repository.entities.OperationLog;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.util.ContentCachingRequestWrapper;

/**
 *
 * @author jaguilar
 */
@Component
public class LogInterceptor implements HandlerInterceptor {

    private static final Logger LOGGER = LoggerFactory.getLogger(LogInterceptor.class);
    private OperationLogDao logRepository;

    public LogInterceptor(OperationLogDao logRepository) {
        this.logRepository = logRepository;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        LOGGER.debug("preHandle()");
        OperationLog log = new OperationLog();
        log.setDate(new Date());
        log.setOperation(request.getServletPath().substring(4));
        if (log.getOperation().length() > 50) {
            log.setOperation(log.getOperation().substring(0, 50));
        }
        LOGGER.trace("Path: {}", log.getOperation());
        if (request.getAttribute("USER_UID") != null) {
            log.setUidUser((UUID) request.getAttribute("USER_UID"));
            log.setDetails("");
            log = logRepository.save(log);
            request.setAttribute("LOG_ID", log.getOperationId());
        }
        /*
        else if (log.getOperation().endsWith("request_token")) {
            HttpServletRequest requestCache = new ContentCachingRequestWrapper(request);
            String body = requestCache.getReader()
                    .lines()
                    .collect(Collectors.joining());
            LOGGER.trace(body);
        }
         */
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        LOGGER.debug("afterCompletion()");
        Integer idLog = (Integer) request.getAttribute("LOG_ID");
        if (idLog != null && idLog > 0) {
            Optional<OperationLog> opLog = logRepository.findById(idLog);
            if (opLog.isPresent()) {
                OperationLog log = opLog.get();
                log.setDetails(log.getDetails() + ",STATUS=" + response.getStatus());
                logRepository.save(log);
            }
        } else {
            LOGGER.trace("OP WITH NO LOG");
            String userUid = response.getHeader("USER_UID");
            OperationLog log = new OperationLog();
            log.setDate(new Date());
            log.setOperation(request.getServletPath().substring(4));
            if (StringUtils.hasText(userUid)) {
                try {

                    log.setUidUser(UUID.fromString(userUid));
                    log.setDetails("STATUS=" + response.getStatus());
                    logRepository.save(log);
                } catch (Exception ex2) {
                    LOGGER.warn("ERROR saving log", ex2);
                }
            } else if (log.getOperation().endsWith("request_token")) {
                String email = (String) request.getAttribute("EMAIL");
                log.setDetails("USER:" + email + ""
                + " STATUS=" + response.getStatus());
                logRepository.save(log);
            }
        }
    }

}
