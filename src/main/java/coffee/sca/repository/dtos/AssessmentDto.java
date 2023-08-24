package coffee.sca.repository.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.Date;

/**
 *
 * @author jaguilar
 */
@Schema(
        name = "Coffee Assessment",
        description = "Coffee assessment according the the 2023 SCA Value System. "
                + "No specific section is required but at least one section should be uploaded.",
        type = "object",
        requiredProperties = {"cupperId","sampleId"}
)
public class AssessmentDto {
    @Schema(description = "Unique identifier of a Cupper within the context of a cupping session."
        + " It might bear no conection to a unique identifier within the app.")
    private String cupperId;
    @Schema(description = "Unique identifier of a sample within the context of the cupping session."
            + " It might bear no conection to a unique identifier within the app.")
    private String sampleId;
    @Schema(description = "Assessment type such as: simple, example, combined.")
    private String assessmentType;
    private boolean isBlind;
    private String purpose;
    private Date date;
    
    private AssessmentPhysicalSectionDto physicalSection;
    private AssessmentDescriptiveSectionDto descriptiveSection;
    private AssessmentAffectiveSectionDto affectiveSection;
    private AssessmentExtrinsicSectionDto extrinsicSection;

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
    
     public String getAssessmentType() {
        return assessmentType;
    }

    public void setAssessmentType(String assessmentType) {
        this.assessmentType = assessmentType;
    }

    public boolean isIsBlind() {
        return isBlind;
    }

    public void setIsBlind(boolean isBlind) {
        this.isBlind = isBlind;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    

    public AssessmentPhysicalSectionDto getPhysicalSection() {
        return physicalSection;
    }

    public void setPhysicalSection(AssessmentPhysicalSectionDto physicalSection) {
        this.physicalSection = physicalSection;
    }

    public AssessmentDescriptiveSectionDto getDescriptiveSection() {
        return descriptiveSection;
    }

    public void setDescriptiveSection(AssessmentDescriptiveSectionDto descriptiveSection) {
        this.descriptiveSection = descriptiveSection;
    }

    public AssessmentAffectiveSectionDto getAffectiveSection() {
        return affectiveSection;
    }

    public void setAffectiveSection(AssessmentAffectiveSectionDto affectiveSection) {
        this.affectiveSection = affectiveSection;
    }

    public AssessmentExtrinsicSectionDto getExtrinsicSection() {
        return extrinsicSection;
    }

    public void setExtrinsicSection(AssessmentExtrinsicSectionDto extrinsicSection) {
        this.extrinsicSection = extrinsicSection;
    }
    
    
}
