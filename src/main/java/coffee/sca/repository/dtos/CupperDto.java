package coffee.sca.repository.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 *
 * @author jaguilar
 */
@Schema(
        name = "Coffee Cupper",
        description = "Cupper that performed an assessment. "
                + "This contains non-personal information but it should allow to estimate the number of cuppers using the app and the SCA Value System ",
        type = "object",
        requiredProperties = {"id"}
)
public class CupperDto {
    @Schema(description = "Unique identifier of a Cupper within the app.")    
    private String id;
    private String country;
    @Schema(description = "Self specified role in the coffee chain.")
    private String role;
    @Schema(description = "Extra information.")
    private String otherInformation;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getOtherInformation() {
        return otherInformation;
    }

    public void setOtherInformation(String otherInformation) {
        this.otherInformation = otherInformation;
    }
    
    
    
}
