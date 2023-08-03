package coffee.sca.repository.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import java.util.UUID;

/**
 *
 * @author jaguilar
 */
@Entity
@Table(name = "affective_values")
@IdClass(AffectiveValuePk.class)
public class AffectiveValue {

    @Id
    @Column(name = "uid_assessment")
    private UUID uidAssessment;
    @Id
    @Column(name = "sensory_name")
    private String sensoryName;
    @Column(name = "impression_of_quality")
    private Integer impressionOfQuality;
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "description_id", referencedColumnName = "description_id")
    private AffectiveDescription description;

    @Transient
    private String comments;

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

    public Integer getImpressionOfQuality() {
        return impressionOfQuality;
    }

    public void setImpressionOfQuality(Integer impressionOfQuality) {
        this.impressionOfQuality = impressionOfQuality;
    }

    public AffectiveDescription getDescription() {
        return description;
    }

    public void setDescription(AffectiveDescription description) {
        this.description = description;
    }

    public String getComments() {
        return description != null ? description.getComments() : null;
    }

    public void setComments(String comments) {
        if (comments != null && comments.trim().length() > 0) {
            if (description == null) {
                description = new AffectiveDescription();
            }
            this.comments = comments;
            this.description.setComments(comments);
        }
    }

    @Override
    public String toString() {
        return "AffectiveValue{" + sensoryName + ", " + impressionOfQuality + '}';
    }

}
