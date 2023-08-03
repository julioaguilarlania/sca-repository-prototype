package coffee.sca.repository.entities;

import java.io.Serializable;
import java.util.UUID;

/**
 *
 * @author jaguilar
 */
public class AffectiveValuePk implements Serializable {
    private UUID uidAssessment;
    private String sensoryName;

    public UUID getAssessmentUUID() {
        return uidAssessment;
    }

    public void setAssessmentUUID(UUID uidAssessment) {
        this.uidAssessment = uidAssessment;
    }

    public String getSensoryName() {
        return sensoryName;
    }

    public void setSensoryName(String sensoryName) {
        this.sensoryName = sensoryName;
    }
    
    
}
