package coffee.sca.repository.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.util.UUID;

/**
 *
 * @author Jaguilar
 */
@Entity
public class AssessmentCatas {

    @Id
    private UUID uidAssessment;
    private String catasIds;

    public UUID getUidAssessment() {
        return uidAssessment;
    }

    public void setUidAssessment(UUID uidAssessment) {
        this.uidAssessment = uidAssessment;
    }

    public String getCatasIds() {
        return catasIds;
    }
    
    public String[] getCatasIdsArray() {
        if (catasIds == null || catasIds.isBlank()) {
            return new String[]{};
        }
        else {
            return catasIds.split(",");
        }
    }

    public void setCatasIds(String catasIds) {
        this.catasIds = catasIds;
    }
}
