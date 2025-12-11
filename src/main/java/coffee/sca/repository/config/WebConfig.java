package coffee.sca.repository.config;

import coffee.sca.repository.spring.AuthenticationInterceptor;
import coffee.sca.repository.rest.LogInterceptor;
import coffee.sca.repository.spring.DuplicateSessionValidationArgumentResolver;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 *
 * @author jaguilar
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    private static final Logger LOGGER = LoggerFactory.getLogger(WebConfig.class);
    private final AuthenticationInterceptor auth;
    private final LogInterceptor log;
    private final DuplicateSessionValidationArgumentResolver cuppingSessionRequestHandler;

    public WebConfig(AuthenticationInterceptor auth, LogInterceptor log, DuplicateSessionValidationArgumentResolver cuppingSessionRequestHandler) {
        this.auth = auth;
        this.log = log;
        this.cuppingSessionRequestHandler = cuppingSessionRequestHandler;
    }
 
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        if (auth != null) {
            registry.addInterceptor(auth)
                    .addPathPatterns("/api/**")
                    .excludePathPatterns(
                            "/api/users/register",
                            "/api/auth/request_token");
        }
        if (log != null) {
            registry.addInterceptor(log)
                    .addPathPatterns("/api/**")
                    .order(Ordered.LOWEST_PRECEDENCE);
        }
    }

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addRedirectViewController("/v3/api-docs", "/api-docs");
    }

    @Override
    public void addArgumentResolvers(List<HandlerMethodArgumentResolver> resolvers) {
        resolvers.add(cuppingSessionRequestHandler);
    }
    
    
}
