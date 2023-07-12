/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package coffee.sca.repository.entities;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

/**
 *
 * @author JulioAguilar
 */
@Entity
@Table(name = "affective_defect")
@NamedQueries({
    @NamedQuery(name = "AffectiveDefect.findAll", query = "SELECT a FROM AffectiveDefect a")})
public class AffectiveDefect implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "defect_id", columnDefinition = "uuid")
    private Integer defectId;
    @Basic(optional = false)
    @Column(name = "cup_number")
    private int cupNumber;
    @Column(name = "is_non_uniform")
    private Boolean isNonUniform;
    @Column(name = "has_defective")
    private Boolean hasDefective;
    @JoinColumn(name = "uid_assessment", referencedColumnName = "uid_assessment")
    @ManyToOne(optional = false)
    private AssessmentAffective uidAssessment;

    public AffectiveDefect() {
    }

    public AffectiveDefect(Integer defectId) {
        this.defectId = defectId;
    }

    public AffectiveDefect(Integer defectId, int cupNumber) {
        this.defectId = defectId;
        this.cupNumber = cupNumber;
    }

    public Integer getDefectId() {
        return defectId;
    }

    public void setDefectId(Integer defectId) {
        this.defectId = defectId;
    }

    public int getCupNumber() {
        return cupNumber;
    }

    public void setCupNumber(int cupNumber) {
        this.cupNumber = cupNumber;
    }

    public Boolean getIsNonUniform() {
        return isNonUniform;
    }

    public void setIsNonUniform(Boolean isNonUniform) {
        this.isNonUniform = isNonUniform;
    }

    public Boolean getHasDefective() {
        return hasDefective;
    }

    public void setHasDefective(Boolean hasDefective) {
        this.hasDefective = hasDefective;
    }

    public AssessmentAffective getUidAssessment() {
        return uidAssessment;
    }

    public void setUidAssessment(AssessmentAffective uidAssessment) {
        this.uidAssessment = uidAssessment;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (defectId != null ? defectId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AffectiveDefect)) {
            return false;
        }
        AffectiveDefect other = (AffectiveDefect) object;
        if ((this.defectId == null && other.defectId != null) || (this.defectId != null && !this.defectId.equals(other.defectId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "coffee.sca.repository.entities.AffectiveDefect[ defectId=" + defectId + " ]";
    }
    
}
