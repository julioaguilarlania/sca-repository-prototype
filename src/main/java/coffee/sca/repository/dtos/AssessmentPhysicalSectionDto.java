package coffee.sca.repository.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.stream.Stream;

/**
 *
 * @author jaguilar
 */
@Schema(
        name = "Assessment Physical Section",
        type = "object",
        description = "Physical section of a coffee sample assessment"
)
public class AssessmentPhysicalSectionDto {

    private String coffeeColor;
    private String appearence;
    private String description;
    private String beanSize;
    private String moisturePercentage;
    private String chemicalDescription;
    private String waterActivity;    

    private static boolean isNotEmpty(String s) {
        if (s == null) return false;
        if (s.isBlank()) return false;
        return true;
    }
    
    public boolean hasValidData() {
        return Stream.of(coffeeColor, appearence, description, beanSize, 
                moisturePercentage, chemicalDescription, waterActivity)
                .anyMatch(AssessmentPhysicalSectionDto::isNotEmpty);
    }
   
    public String getCoffeeColor() {
        return coffeeColor;
    }

    public void setCoffeeColor(String coffeeColor) {
        this.coffeeColor = coffeeColor;
    }

    public String getAppearence() {
        return appearence;
    }

    public void setAppearence(String appearence) {
        this.appearence = appearence;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getBeanSize() {
        return beanSize;
    }

    public void setBeanSize(String beanSize) {
        this.beanSize = beanSize;
    }

    public String getMoisturePercentage() {
        return moisturePercentage;
    }

    public void setMoisturePercentage(String moisturePercentage) {
        this.moisturePercentage = moisturePercentage;
    }

    public String getChemicalDescription() {
        return chemicalDescription;
    }

    public void setChemicalDescription(String chemicalDescription) {
        this.chemicalDescription = chemicalDescription;
    }

    public String getWaterActivity() {
        return waterActivity;
    }

    public void setWaterActivity(String waterActivity) {
        this.waterActivity = waterActivity;
    }
    
    
}
