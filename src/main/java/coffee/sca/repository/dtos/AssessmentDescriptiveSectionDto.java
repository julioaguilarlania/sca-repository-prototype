package coffee.sca.repository.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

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
    private String additionalInfo;
    private List<DescriptiveValueDto> values;
    private List<DescriptiveCataValueDto> cataValues;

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
