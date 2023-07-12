package coffee.sca.repository.dtos;

import java.util.Set;

/**
 *
 * @author jaguilar
 */
public class CuppingSessionDto {
    private Set<CoffeeSampleDto> samples;
    private Set<CupperDto> tasters;
    private Set<AssessmentDto> assessments;

    public Set<CoffeeSampleDto> getSamples() {
        return samples;
    }

    public void setSamples(Set<CoffeeSampleDto> samples) {
        this.samples = samples;
    }

    public Set<CupperDto> getTasters() {
        return tasters;
    }

    public void setTasters(Set<CupperDto> tasters) {
        this.tasters = tasters;
    }

    public Set<AssessmentDto> getAssessments() {
        return assessments;
    }

    public void setAssessments(Set<AssessmentDto> assessments) {
        this.assessments = assessments;
    }
}
