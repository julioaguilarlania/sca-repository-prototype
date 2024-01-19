package coffee.sca.repository.entities;

import java.io.Serializable;
import java.util.UUID;

/**
 *
 * @author jaguilar
 */
public class DescriptiveCataPk implements Serializable {

    private UUID uidAssessment;
    private Integer cataId;

    public UUID getAssessmentUUID() {
        return uidAssessment;
    }

    public void setAssessmentUUID(UUID uidAssessment) {
        this.uidAssessment = uidAssessment;
    }

    public Integer getCataId() {
        return cataId;
    }

    public void setCataId(Integer cataId) {
        this.cataId = cataId;
    }
}
