package coffee.sca.repository.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 *
 * @author JulioAguilar
 */
@Schema(
        name = "RegistrationRequest",
        description = "SCA Repository registration request",
        requiredProperties = {"name","email","role"},
        type = "object"
)
public class RegistrationRequestDto {
    @Schema(name = "name", example = "CoffeeTastingApp")
    private String name;
    @Schema(name = "email", example = "app_uploads@example.com")
    private String email;
    @Schema(name = "role", description="Role name: APPLICATION,RESEARCHER", example = "APPLICATION")
    private String role;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
    
    
}
