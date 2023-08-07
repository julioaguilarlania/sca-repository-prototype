package coffee.sca.repository.dtos;

import java.util.List;

/**
 *
 * @author jaguilar
 */
public class AssessmentDescriptiveSectionDto {
    private static final long serialVersionUID = 1L;
    private String additionalInfo;
    private List<DescriptiveValueDto> values;
    private List<DescriptiveCataValueDto> cataValues;
}
