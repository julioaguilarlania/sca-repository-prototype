package coffee.sca.repository.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.Date;

/**
 *
 * @author JulioAguilar
 */
@Schema(
        name = "Access token",
        type = "object",
        description = "Container of the token to send as authorization.",
        requiredProperties = {"token"}
)
public class AccessToken {
    @Schema(description = "Access token to use in the Bearer authorization header")
    String token;
    @Schema(description = "Creation date relative to the server")
    Date creationDate;
    @Schema(description = "Expiration date relative to the server")
    Date expirationDate;
    @Schema(description = "Expiration period in minutes")
    Integer expiration;
    @Schema(description = "Expiration period in minutes")
    Integer expirationInMinutes;

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    public Date getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(Date expirationDate) {
        this.expirationDate = expirationDate;
    }
    
    public Integer getExpiration() {
        return expiration;
    }

    public void setExpiration(Integer expiration) {
        this.expiration = expiration;
    }

    public Integer getExpirationInMinutes() {
        return expirationInMinutes;
    }

    public void setExpirationInMinutes(Integer expirationInMinutes) {
        this.expirationInMinutes = expirationInMinutes;
    }
    
    
    
    
}
