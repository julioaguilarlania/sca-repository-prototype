package coffee.sca.repository.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.Date;
import java.util.Set;
import java.util.stream.Collectors;

/**
 *
 * @author jaguilar
 */
@Schema(
        name = "Cupping Session",
        type = "object",
        description = "Container for a cupping session elements.",
        requiredProperties = {"samples","cuppers","assessments","date"}
)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CuppingSessionDto implements Cloneable {
    @Schema(description = "Date of the session")
    private Date date;
    @Schema(description = "Id provided by the App")
    private String providerId;
    @Schema(description = "Any notes of the description")
    private String notes;
    @Schema(description = "Description of the cups")
    private String cupDescription;
    @Schema(description = "API version. 1 for the inicial SCA specification and 2 for the June 2024 revision.", 
            allowableValues = {"1","2"},
            defaultValue = "1")
    private Integer apiVersion;
    
    @Schema(description = "Coffee samples evaluated in the session")
    private Set<CoffeeSampleDto> samples;
    @Schema(description = "Assesments as per the SCA Value System. Each entry pertains a coffee sample and a cupper.")
    private Set<AssessmentDto> assessments;
    @Schema(description = "Minimal informatio about the cuppers")
    private Set<CupperDto> cuppers;

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getNumber() {
        return providerId;
    }

    public void setNumber(String number) {
        this.providerId = number;
    }

    public String getProviderId() {
        return providerId;
    }

    public void setProviderId(String providerId) {
        this.providerId = providerId;
    }
    
    

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getCupDescription() {
        return cupDescription;
    }

    public void setCupDescription(String cupDescription) {
        this.cupDescription = cupDescription;
    }

    public Integer getApiVersion() {
        return apiVersion;
    }

    public void setApiVersion(Integer apiVersion) {
        this.apiVersion = apiVersion;
    }

    public Set<CoffeeSampleDto> getSamples() {
        return samples;
    }

    public void setSamples(Set<CoffeeSampleDto> samples) {
        this.samples = samples;
    }

    public Set<AssessmentDto> getAssessments() {
        return assessments;
    }

    public void setAssessments(Set<AssessmentDto> assessments) {
        this.assessments = assessments;
    }

    public Set<CupperDto> getCuppers() {
        return cuppers;
    }

    public void setCuppers(Set<CupperDto> cuppers) {
        this.cuppers = cuppers;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        super.clone();
        CuppingSessionDto clone = new CuppingSessionDto();
        
        clone.setApiVersion(this.apiVersion);
        clone.setCupDescription(this.cupDescription);
        clone.setDate(this.date);
        clone.setNotes(this.notes);
        clone.setNumber(this.getNumber());
        clone.setProviderId(this.providerId);
        
        clone.setSamples(this.samples);
        
        Set<AssessmentDto> assessmentsCopy = this.assessments
                .stream()
                .map(a -> {
                    try { return (AssessmentDto) a.clone();}
                    catch (CloneNotSupportedException e) { throw new RuntimeException(e); }
                })
                .collect(Collectors.toSet());
        clone.setAssessments(assessmentsCopy);
        return clone;
    }
    
    

}
