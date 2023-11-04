package coffee.sca.repository;

import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 *
 * @author JulioAguilar
 */
@SpringBootApplication
@SecurityScheme(name = "BearerToken", type = SecuritySchemeType.HTTP,scheme = "bearer", bearerFormat = "plain")
public class ScaRepositoryPrototype {

    public static void main(String[] args) {
        SpringApplication.run(ScaRepositoryPrototype.class, args);
    }
}
