package coffee.sca.repository.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 *
 * @author jaguilar
 */
@Schema(
        name = "Descriptive CATA Value",
        type = "object",
        description = "Chose All That Apply Value",
        requiredProperties = {"section","cataName"}
)
public class DescriptiveCataValueDto {
    private String section;
    private String cataName;

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public String getCataName() {
        return cataName;
    }

    public void setCataName(String cataName) {
        this.cataName = cataName;
    }
    
    
}
