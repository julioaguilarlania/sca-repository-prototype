package coffee.sca.repository.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 *
 * @author jaguilar
 */
@Schema(
        name = "Authorization Request",
        description = "Data to request an access token",
        type = "object"
)
public class AuthRequestDto {
    private String email;
    private String access_key;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAccess_key() {
        return access_key;
    }

    public void setAccess_key(String access_key) {
        this.access_key = access_key;
    }
    
}
