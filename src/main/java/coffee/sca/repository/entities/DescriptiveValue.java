package coffee.sca.repository.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.util.UUID;

/**
 *
 * @author jaguilar
 */
@Entity
@Table(name="descriptive_values")
@IdClass(DescriptiveValuePk.class)
public class DescriptiveValue {
    @Id
    @Column(name = "uid_assessment")
    private UUID uidAssessment;
    @Id
    @Column(name = "sensory_name")
    private String sensoryName;
    @Column(name = "intensity")
    private Integer intensity;
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "elicited_id", referencedColumnName = "elicited_id")
    private ElicitedDescriptor descriptor;

    public UUID getUidAssessment() {
        return uidAssessment;
    }

    public void setUidAssessment(UUID uidAssessment) {
        this.uidAssessment = uidAssessment;
    }

    public String getSensoryName() {
        return sensoryName;
    }

    public void setSensoryName(String sensoryName) {
        this.sensoryName = sensoryName;
    }

    public Integer getIntensity() {
        return intensity;
    }

    public void setIntensity(Integer intensity) {
        this.intensity = intensity;
    }

    public ElicitedDescriptor getDescriptor() {
        return descriptor;
    }

    public void setDescriptor(ElicitedDescriptor descriptor) {
        this.descriptor = descriptor;
    }
    
    @Override
    public String toString() {
        return "DescriptiveValue{" + sensoryName + ", " + intensity + '}';
    }
}
