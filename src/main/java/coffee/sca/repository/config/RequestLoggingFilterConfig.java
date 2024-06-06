package coffee.sca.repository.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.web.filter.CommonsRequestLoggingFilter;

/**
 *
 * @author Jaguilar
 */
@Configuration
@Profile("dev")
public class RequestLoggingFilterConfig {

    private static final Logger LOGGER = LoggerFactory.getLogger(RequestLoggingFilterConfig.class);

    @Bean
    public CommonsRequestLoggingFilter logFilter() {
        LOGGER.debug("logFilter config");
        CommonsRequestLoggingFilter filter = new CommonsRequestLoggingFilter();
        filter.setIncludeQueryString(true);
        filter.setIncludePayload(true);
        filter.setMaxPayloadLength(50000);
        filter.setIncludeHeaders(true);
        filter.setAfterMessagePrefix("REQUEST DATA: ");
        return filter;
    }
}
