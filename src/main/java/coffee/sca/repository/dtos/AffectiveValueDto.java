package coffee.sca.repository.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 *
 * @author jaguilar
 */
@Schema(
    name = "Affective Value",
    type = "object",
    description = "Affective Value impression",
    requiredProperties = {"sensoryName","impressionOfQuality"}
)
public class AffectiveValueDto {
    @Schema(description = "Sensory name.", allowableValues = {"Fragrance","Aroma","Flavor","Aftertaste","Acidity","Sweetness","Mouthfeel","Overall"})
    String sensoryName;
    @Schema(description = "Impression of quality. Integer between 1 and 9.")
    Integer impressionOfQuality;
    @Schema(description = "Additional comments.")
    String comments;

    public String getSensoryName() {
        return sensoryName;
    }

    public void setSensoryName(String sensoryName) {
        this.sensoryName = sensoryName;
    }

    public Integer getImpressionOfQuality() {
        return impressionOfQuality;
    }

    public void setImpressionOfQuality(Integer impressionOfQuality) {
        this.impressionOfQuality = impressionOfQuality;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }
    
    @Override
    public String toString() {
        return "AffectiveValueDto {" + sensoryName + ", " + impressionOfQuality + '}';
    }
}
