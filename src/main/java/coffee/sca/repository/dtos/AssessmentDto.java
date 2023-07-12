package coffee.sca.repository.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 *
 * @author jaguilar
 */
@Schema(
        name = "Coffee Assessment",
        description = "Coffee assessment according the the 2023 SCA Value System",
        type = "object"
)
public class AssessmentDto {
    @Schema(description = "Unique identifier of a Cupper within the context of a cupping session."
        + " It might bear no conection to a unique identifier within the app.")
    private String cupperId;
    @Schema(description = "Unique identifier of a sample within the context of the cupping session."
            + " It might bear no conection to a unique identifier within the app.")
    private String sampleId;
    private Object physicalSection;
    private Object descriptiveSection;
    private Object affectiveSection;
    private Object extrinsicSection;

    public String getCupperId() {
        return cupperId;
    }

    public void setCupperId(String cupperId) {
        this.cupperId = cupperId;
    }

    public String getSampleId() {
        return sampleId;
    }

    public void setSampleId(String sampleId) {
        this.sampleId = sampleId;
    }

    public Object getPhysicalSection() {
        return physicalSection;
    }

    public void setPhysicalSection(Object physicalSection) {
        this.physicalSection = physicalSection;
    }

    public Object getDescriptiveSection() {
        return descriptiveSection;
    }

    public void setDescriptiveSection(Object descriptiveSection) {
        this.descriptiveSection = descriptiveSection;
    }

    public Object getAffectiveSection() {
        return affectiveSection;
    }

    public void setAffectiveSection(Object affectiveSection) {
        this.affectiveSection = affectiveSection;
    }

    public Object getExtrinsicSection() {
        return extrinsicSection;
    }

    public void setExtrinsicSection(Object extrinsicSection) {
        this.extrinsicSection = extrinsicSection;
    }
    
    
}
