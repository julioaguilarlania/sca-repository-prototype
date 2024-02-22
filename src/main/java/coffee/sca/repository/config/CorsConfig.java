package coffee.sca.repository.config;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;

/**
 *
 * @author Jaguilar
 */
@Configuration
@Profile("dev")
public class CorsConfig implements CorsConfigurationSource {
    
    private final static Logger LOGGER = LoggerFactory.getLogger(CorsConfig.class);

    @Override
    public CorsConfiguration getCorsConfiguration(HttpServletRequest request) {
        LOGGER.debug("getCorsConfiguration");
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(List.of("http://localhost:5173"));
        return config;
    }
    
}
