package coffee.sca.repository.rest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

/**
 *
 * @author jc_ag
 */
@ControllerAdvice
public class JsonFormatExceptionHandler extends ResponseEntityExceptionHandler {
    
    private static final Logger LOGGER = LoggerFactory.getLogger(JsonFormatExceptionHandler.class);

    @Override
    protected ResponseEntity<Object> handleHttpMessageNotReadable(
            HttpMessageNotReadableException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request
    ) {
        logger.debug("error", ex);
        return handleExceptionInternal(ex, 
            "{\"error\":\"" + extractMessage(ex) + "\"}",
            new HttpHeaders(), 
            HttpStatus.UNPROCESSABLE_ENTITY, request);
    }
    
    private String extractMessage(Exception ex) {
        String message = "";
        LOGGER.debug(ex.getMessage());
        if (ex.getMessage() == null) {
            logger.warn("Error without a message", ex);
            message = ex.getClass().getName();
        }
        else if (ex.getMessage().contains("JSON parse error")
                || ex.getMessage().contains("body is missing")) {
            message = ex.getMessage();
        }
        else {
            logger.warn("error", ex);            
        }
        return removeJavaDetails(message);
    }
    
    private String removeJavaDetails(String originalMessage) {
        String message = originalMessage
                .replace("java.lang.", "")
                .replace("java.util.", "")
                .replace("cofee.sca.repository.dtos","")
                .replace("Integer", "integer")
                .replace("String", "string")
                .replace("HashSet", "set");
        if (message.contains("body is missing")) {
            message = message.split(":")[0];
        }
        return message;
    }
}
