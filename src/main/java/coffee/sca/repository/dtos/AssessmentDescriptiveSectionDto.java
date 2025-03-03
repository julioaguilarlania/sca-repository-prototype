package coffee.sca.repository.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author jaguilar
 */
@Schema(
        name = "Assessment Descriptive Section",
        type = "object",
        description = "Descritive section of a coffee sample assessment"
)
public class AssessmentDescriptiveSectionDto {
    private static final long serialVersionUID = 1L;
    private static final Logger LOGGER = LoggerFactory.getLogger(AssessmentDescriptiveSectionDto.class);
    
    private String additionalInfo;
    private List<DescriptiveValueDto> values;
    private List<DescriptiveCataValueDto> cataValues;

    
    private static boolean isNotEmpty(String s) {
        if (s == null) return false;
        if (s.isBlank()) return false;
        return true;
    }
    
    public boolean hasValidData() {
        boolean hasValues = false;
        if (values != null) {
            for (int ii = 0; ii < values.size(); ii++) {
                DescriptiveValueDto value = values.get(ii);
                if (value.getIntensity() != null) {
                    int ioq = value.getIntensity();
                    LOGGER.trace("{} -> {}", value.getSensoryName(), value.getIntensity());
                    if (ioq >= 1 && ioq <=15) { 
                        hasValues = true;
                        continue;
                    }
                    else {
                        values.set(ii, null);
                    }
                }
                else {
                    LOGGER.trace("{} removed", value.getSensoryName());
                    values.set(ii, null);
                }
            }
            values = values.stream().filter(v -> v != null).toList();
            hasValues = hasValues || values.size() > 0;
            LOGGER.trace("has values: {}", hasValues);
            
        }
        
        boolean hasCataValues = false;
        if (cataValues != null) {
            for (int ii = 0; ii < cataValues.size(); ii++) {
                DescriptiveCataValueDto value = cataValues.get(ii);
                if (value.getValues() != null && !value.getValues().isEmpty()) {
                    hasCataValues = true;
                    continue;
                }
                else {
                    cataValues.set(ii, null);
                }
            }
            cataValues = cataValues.stream().filter(v -> v != null).toList();
            hasCataValues = hasCataValues || cataValues.size() > 0;
            LOGGER.trace("has cata values: {}", hasCataValues);
        }
        
        return hasValues || hasCataValues ||
                isNotEmpty(additionalInfo);
    }
    
    public String getAdditionalInfo() {
        return additionalInfo;
    }

    public void setAdditionalInfo(String additionalInfo) {
        this.additionalInfo = additionalInfo;
    }

    public List<DescriptiveValueDto> getValues() {
        return values;
    }

    public void setValues(List<DescriptiveValueDto> values) {
        this.values = values;
    }

    public List<DescriptiveCataValueDto> getCataValues() {
        return cataValues;
    }

    public void setCataValues(List<DescriptiveCataValueDto> cataValues) {
        this.cataValues = cataValues;
    }


    
}
