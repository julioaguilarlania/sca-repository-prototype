package coffee.sca.repository.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 *
 * @author JulioAguilar
 */
@Schema(
        name = "User",
        description = "SCA Repository user",
        type = "object"
)
public class UserDto {
    private String name;
    private String email;
}
