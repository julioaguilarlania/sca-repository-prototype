package coffee.sca.repository.dtos;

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
        description = "Container for a cupping session elements"
)
public class CuppingSessionDto {
    private Date sessionDate;
    private String sessionNumber;
    private String sessionNotes;
    private String cupDescription;
    
    @Schema(description = "Coffee samples evaluated in the session")
    private Set<CoffeeSampleDto> samples;
    @Schema(description = "Basic information of the cuppers")
    private Set<CupperDto> cuppers;
    @Schema(description = "Assesments as per the SCA Value System. Each entry pertains a coffee sample and a cupper.")
    private Set<AssessmentDto> assessments;

    public Date getSessionDate() {
        return sessionDate;
    }

    public void setSessionDate(Date sessionDate) {
        this.sessionDate = sessionDate;
    }

    public String getSessionNumber() {
        return sessionNumber;
    }

    public void setSessionNumber(String sessionNumber) {
        this.sessionNumber = sessionNumber;
    }

    public String getSessionNotes() {
        return sessionNotes;
    }

    public void setSessionNotes(String sessionNotes) {
        this.sessionNotes = sessionNotes;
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
