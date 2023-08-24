package coffee.sca.repository.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 *
 * @author jaguilar
 */
@Schema(
        name = "Coffee Cupper",
        description = "Cupper that performed an assessment",
        type = "object",
        requiredProperties = {"id"}
)
public class CupperDto {
    @Schema(description = "Unique identifier of a Cupper within the context of a cupping session."
        + " It might bear no conection to a unique identifier within the app.")    
    private String id;
    @Schema(description = "Optional email. If it's specified it might be used to link"
            + "information through different cupping sessions.")
    private String email;
    private String name;
    private CompanyDto company;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CompanyDto getCompany() {
        return company;
    }

    public void setCompany(CompanyDto company) {
        this.company = company;
    }
    
    
}
