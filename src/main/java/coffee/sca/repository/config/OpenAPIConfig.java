package coffee.sca.repository.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

/**
 *
 * @author jaguilar
 */
@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "SCA Coffee Value Assessment Repository API.",
                description = "API for the Coffee Value Assessment System"
                        + " repository defined by the Specialty Coffee Association."
                        + " Latest revision made in June 2024.",
                version = "2.0",
                contact = @Contact(name = "Mario Fernández-Alduenda", email = "mariof@sca.coffee")
        ),
        servers = {
            @Server(url = "http://sca-api.lania.mx/")
        },
        security = @SecurityRequirement(name="BearerToken")
)
public class OpenAPIConfig {

}
