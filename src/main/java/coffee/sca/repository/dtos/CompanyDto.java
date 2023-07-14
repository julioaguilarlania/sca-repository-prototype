package coffee.sca.repository.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 *
 * @author JulioAguilar
 */
@Schema(
        name = "Company",
        description = "Cupper's company or business. The focus is in general information for statistics and not in any identifying information.",
        type = "object"
)
public class CompanyDto {
    @Schema(description = "Trader, Seller, Farmer, etc.")
    private String businessType;
    private String description;
    private String companySize;
    private String country;
    
    public String getBusinessType() {
        return businessType;
    }

    public void setBusinessType(String businessType) {
        this.businessType = businessType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCompanySize() {
        return companySize;
    }

    public void setCompanySize(String companySize) {
        this.companySize = companySize;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
}
