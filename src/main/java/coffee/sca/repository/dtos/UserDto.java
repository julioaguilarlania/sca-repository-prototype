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
    @Schema(name = "id", format = "uuid", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String id;
    @Schema(name = "name", example = "CoffeeTastingApp")
    private String name;
    @Schema(name = "email", example = "app_uploads@example.com")
    private String email;
    @Schema(name = "status", description="REQUEST,ACTIVE,INACTIVE", example = "ACTIVE")
    private String status;
    @Schema(name = "role", description="Role name: APPLICATION,RESEARCHER", example = "APPLICATION")
    private String role;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
    
    
}
