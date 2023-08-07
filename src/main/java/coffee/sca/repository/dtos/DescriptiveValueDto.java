package coffee.sca.repository.dtos;

import coffee.sca.repository.entities.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 *
 * @author jaguilar
 */
public class DescriptiveValueDto {
    private String sensoryName;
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
