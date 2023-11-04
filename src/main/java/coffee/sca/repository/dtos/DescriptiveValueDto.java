package coffee.sca.repository.dtos;

import coffee.sca.repository.entities.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 *
 * @author jaguilar
 */
@Schema(
        name = "Descriptive Value",
        type = "object",
        description = "Descriptive Value Intensity",
        requiredProperties = {"sensoryName","intensity"}
)
public class DescriptiveValueDto {
    @Schema(description = "Sensory name.", allowableValues = {"Fragrance","Aroma","Flavor","Aftertaste","Acidity","Sweetness","Mouthfeel"})
    private String sensoryName;
    @Schema(description = "Integer value between 1 and 15")
    private Integer intensity;
    @JsonIgnore
    private ElicitedDescriptor descriptor;

    public String getSensoryName() {
        return sensoryName;
    }

    public void setSensoryName(String sensoryName) {
        this.sensoryName = sensoryName;
    }

    public Integer getIntensity() {
        return intensity;
    }

    public void setIntensity(Integer intensity) {
        this.intensity = intensity;
    }

    public ElicitedDescriptor getDescriptor() {
        return descriptor;
    }

    public void setDescriptor(ElicitedDescriptor descriptor) {
        this.descriptor = descriptor;
    }
    
    @Override
    public String toString() {
        return "DescriptiveValue{" + sensoryName + ", " + intensity + '}';
    }
}
