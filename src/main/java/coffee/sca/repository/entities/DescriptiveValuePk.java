package coffee.sca.repository.entities;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

/**
 *
 * @author jaguilar
 */
public class DescriptiveValuePk implements Serializable {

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

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 71 * hash + Objects.hashCode(this.uidAssessment);
        hash = 71 * hash + Objects.hashCode(this.sensoryName);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final DescriptiveValuePk other = (DescriptiveValuePk) obj;
        if (!Objects.equals(this.sensoryName, other.sensoryName)) {
            return false;
        }
        return Objects.equals(this.uidAssessment, other.uidAssessment);
    }
    
    
}
