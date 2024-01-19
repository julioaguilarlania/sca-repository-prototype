package coffee.sca.repository.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import java.util.UUID;

/**
 *
 * @author Jaguilar
 */
@Entity
@Table(name = "descriptive_cata")
@IdClass(DescriptiveCataPk.class)
public class DescriptiveCata {
    @Id
    @Column(name = "uid_assessment")
    private UUID uidAssessment;
    
    @Id
    @Column(name = "cata_id")
    private Integer cataId;
    
    @Column(name = "priority")
    private Integer priority;

    public DescriptiveCata() {
    }
    
    public DescriptiveCata(UUID assessmentId, Integer cataId) {
        this.uidAssessment = assessmentId;
        this.cataId = cataId;
    }

    public DescriptiveCata(UUID assessmentId, Integer cataId, Integer priority) {
        this.uidAssessment = assessmentId;
        this.cataId = cataId;
        this.priority = priority;
    }

    
    public UUID getUidAssessment() {
        return uidAssessment;
    }

    public void setUidAssessment(UUID uidAssessment) {
        this.uidAssessment = uidAssessment;
    }

    public Integer getCataId() {
        return cataId;
    }

    public void setCataId(Integer cataId) {
        this.cataId = cataId;
    }

    public Integer getPriority() {
        return priority;
    }

    public void setPriority(Integer priority) {
        this.priority = priority;
    }
    
    
}
