package coffee.sca.repository.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

/**
 *
 * @author jaguilar
 */
@Configuration
public class SecurityConfig {

    @Value("${sca_api.ssl}")
    Boolean usingSSL;
    
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(AbstractHttpConfigurer::disable);
        
        if (usingSSL) {        
            http.requiresChannel(ch -> ch.anyRequest().requiresSecure())
                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll());
        }
        else {
            http.authorizeHttpRequests((auth) -> auth.requestMatchers("/**").permitAll());
        }
        return http.build();
    }
}
