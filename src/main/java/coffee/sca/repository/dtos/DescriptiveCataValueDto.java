package coffee.sca.repository.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

/**
 *
 * @author jaguilar
 */
@Schema(
        name = "Descriptive CATA Value",
        type = "object",
        description = "Chose All That Apply Value",
        requiredProperties = {"section","values"}
)
public class DescriptiveCataValueDto {
    @Schema(description = "Section that encompasses the selected values",
            allowableValues = {"Fragrance/Aroma","Flavor/Aftertaste","Flavor/Afterstate/Main Tastes","Acidity","Mouthfeel"}
    )
    private String section;
    @Schema(description = "Selected values of a section."
            + " In each section, only some of the values are considered, as per the SCA form."
            + " Any value that doesn't match the section will be ignored.",
            allowableValues = {"Berry", "Bitter", "Brown Sugar", "Burnt", "Ceral",
                "Chemical", "Citrus Fruit", "Cocoa", "Dried Fruit", "Fermented", 
                "Floral", "Green/Vegetative", "Metallic", "Mouth-drying", "Musty/Earthy", 
                "Nutty", "Oily", "Roasted", "Rough", "Salty", "Smooth", "Sour", "Spice", 
                "Sweet", "Tobacco/Pipe Tobacco", "Umami", "Vanilla/Vanillin", "Woody"
            })
    private List<String> values;

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public List<String> getValues() {
        return values;
    }

    public void setValues(List<String> values) {
        this.values = values;
    }
    
}
