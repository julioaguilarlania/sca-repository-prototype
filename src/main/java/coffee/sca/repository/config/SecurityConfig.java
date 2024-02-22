package coffee.sca.repository.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

/**
 *
 * @author jaguilar
 */
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf((conf) -> conf.disable());
        
        http.authorizeHttpRequests((auth) -> auth.requestMatchers("/**").permitAll());
        return http.build();
    }
}
