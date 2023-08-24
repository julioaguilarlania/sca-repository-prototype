package coffee.sca.repository.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.Date;
import java.util.Set;

/**
 *
 * @author jaguilar
 */
@Schema(
        name = "Cupping Session",
        type = "object",
        description = "Container for a cupping session elements",
        requiredProperties = {"samples","cuppers","assessments"}
)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CuppingSessionDto {
    private Date date;
    private String number;
    private String notes;
    private String cupDescription;
    
    @Schema(description = "Coffee samples evaluated in the session")
    private Set<CoffeeSampleDto> samples;
    @Schema(description = "Basic information of the cuppers")
    private Set<CupperDto> cuppers;
    @Schema(description = "Assesments as per the SCA Value System. Each entry pertains a coffee sample and a cupper.")
    private Set<AssessmentDto> assessments;

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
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

    
    
    public Set<CoffeeSampleDto> getSamples() {
        return samples;
    }

    public void setSamples(Set<CoffeeSampleDto> samples) {
        this.samples = samples;
    }

    public Set<CupperDto> getCuppers() {
        return cuppers;
    }

    public void setCuppers(Set<CupperDto> cuppers) {
        this.cuppers = cuppers;
    }

    public Set<AssessmentDto> getAssessments() {
        return assessments;
    }

    public void setAssessments(Set<AssessmentDto> assessments) {
        this.assessments = assessments;
    }

}
