package coffee.sca.repository.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author jaguilar
 */
@Schema(
        name = "Coffee Assessment",
        description = "Coffee assessment according the the 2024 revision of the SCA Value Assessment System."
                + "No specific section is required but at least one section should be uploaded.",
        type = "object",
        requiredProperties = {"cupperId","sampleId"}
)
public class AssessmentDto implements Cloneable {
    
    @Schema(description = "Unique identifier of a cofee sample as specified in the `samples` section."
            + " It might bear no conection to a unique identifier within the app.")
    private String sampleId;
    @Schema(description = "Unique identifier of the cupper who made the assessment,"
            + " as specified in the `cuppers` section.")
    private String cupperId;
    @Schema(description = "Assessment type such as: simple, example, combined.")
    private String assessmentType;
    private boolean isBlind;
    private String purpose;
    private Date date;
    
    private AssessmentPhysicalSectionDto physicalSection;
    private AssessmentDescriptiveSectionDto descriptiveSection;
    private AssessmentAffectiveSectionDto affectiveSection;
    private AssessmentExtrinsicSectionDto extrinsicSection;

    public String getSampleId() {
        return sampleId;
    }

    public void setSampleId(String sampleId) {
        this.sampleId = sampleId;
    }

    public String getCupperId() {
        return cupperId;
    }

    public void setCupperId(String cupperId) {
        this.cupperId = cupperId;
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

    @Override
    protected Object clone() throws CloneNotSupportedException {
        super.clone();
        AssessmentDto aCopy = new AssessmentDto();
        
        aCopy.cupperId = this.cupperId;
        aCopy.assessmentType = this.assessmentType;
        aCopy.date = this.date;
        aCopy.isBlind = this.isBlind;
        aCopy.purpose = this.purpose;
        aCopy.sampleId = this.sampleId;

        if (this.physicalSection != null) {
            aCopy.physicalSection = new AssessmentPhysicalSectionDto();
            aCopy.physicalSection.setAppearence(this.physicalSection.getAppearence());
            aCopy.physicalSection.setBeanSize(this.physicalSection.getBeanSize());
            aCopy.physicalSection.setChemicalDescription(this.physicalSection.getChemicalDescription());
            aCopy.physicalSection.setCoffeeColor(this.physicalSection.getCoffeeColor());
            aCopy.physicalSection.setDescription(this.physicalSection.getDescription());
            aCopy.physicalSection.setMoisturePercentage(this.physicalSection.getMoisturePercentage());
            aCopy.physicalSection.setWaterActivity(this.physicalSection.getWaterActivity());
        }
        
        if (this.affectiveSection != null) {
            aCopy.affectiveSection = new AssessmentAffectiveSectionDto();
            aCopy.affectiveSection.setHasDefectMoldy(this.affectiveSection.isHasDefectMoldy());
            aCopy.affectiveSection.setHasDefectPhenolic(this.affectiveSection.isHasDefectPhenolic());
            aCopy.affectiveSection.setHasDefectPotato(this.affectiveSection.isHasDefectPotato());
            aCopy.affectiveSection.setIsScoreCalculated(this.affectiveSection.isIsScoreCalculated());
            aCopy.affectiveSection.setScore(this.affectiveSection.getScore());
            if (this.affectiveSection.getValues() != null) {
                aCopy.affectiveSection.setValues(new ArrayList<>());
                aCopy.affectiveSection.getValues().addAll(this.affectiveSection.getValues());
            }
        }

        if (this.descriptiveSection != null) {
            aCopy.descriptiveSection = new AssessmentDescriptiveSectionDto();
            aCopy.descriptiveSection.setAdditionalInfo(this.descriptiveSection.getAdditionalInfo());
            aCopy.descriptiveSection.setCataValues(new ArrayList<>());
            aCopy.descriptiveSection.getCataValues().addAll(this.descriptiveSection.getCataValues());
            if (this.descriptiveSection.getValues() != null) { 
                aCopy.descriptiveSection.setValues(new ArrayList<>());
                aCopy.descriptiveSection.getValues().addAll(this.descriptiveSection.getValues());
            }
        }
        
        if (this.extrinsicSection != null) {
            aCopy.extrinsicSection = new AssessmentExtrinsicSectionDto();
            aCopy.extrinsicSection.setCertifications(this.extrinsicSection.getCertifications());
            aCopy.extrinsicSection.setFarmingInfo(this.extrinsicSection.getFarmingInfo());
            aCopy.extrinsicSection.setProcessingInfo(this.extrinsicSection.getProcessingInfo());
            aCopy.extrinsicSection.setTradingInfo(this.extrinsicSection.getTradingInfo());
        }
        
        return aCopy;
    }
    
    
}
