/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package coffee.sca.repository.entities;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.util.UUID;

/**
 *
 * @author JulioAguilar
 */
@Entity
@Table(name = "assessment_affective")
public class AssessmentAffective implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "uid_assessment")
    private UUID uidAssessment;
    @Basic(optional=false)
    @Column(name = "assessment_date")
    @Temporal(TemporalType.DATE)
    private Date assessmentDate;
    @Basic
    @Column(name = "assessment_type")
    private String assessmentType;
    @Basic
    @Column
    private boolean isBlind;
    @Column(name = "purpose")
    private String purpose;
    @Basic
    @Column(name = "has_defect_moldy")
    private boolean hasDefectMoldy;
    @Basic
    @Column(name = "has_defect_phenolic")
    private boolean hasDefectPhenolic;
    @Basic
    @Column(name = "has_defect_potato")
    private boolean hasDefectPotato;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "score")
    private BigDecimal score;
    @Basic(optional = false)
    @Column(name = "is_score_calculated")
    private boolean isScoreCalculated;
    @Basic
    @Column(name = "non_uniform_cups")
    private int nonUniformCups;
    @Basic
    @Column(name = "deffective_cups")
    private int deffectiveCups;
    @JoinColumn(name = "uid_sample", referencedColumnName = "uid_sample")
    @ManyToOne(optional = false)
    private CoffeeSample uidSample;
    @JoinColumn(name = "uid_cupper", referencedColumnName = "uid_cupper")
    @ManyToOne(optional = false)
    private Cupper uidCupper;
    @JoinColumn(name = "uid_session", referencedColumnName = "uid_session")
    @ManyToOne
    private CuppingSession uidSession;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "uidAssessment")
    private Collection<AffectiveDefect> affectiveDefectCollection;

    public AssessmentAffective() {
    }

    public AssessmentAffective(UUID uidAssessment) {
        this.uidAssessment = uidAssessment;
    }

    public AssessmentAffective(UUID uidAssessment, Date assessmentDate, String assessmentType, boolean isBlind, boolean hasDefectMoldy, boolean hasDefectPhenolic, boolean hasDefectPotato, BigDecimal score, boolean isScoreCalculated) {
        this.uidAssessment = uidAssessment;
        this.assessmentDate = assessmentDate;
        this.assessmentType = assessmentType;
        this.isBlind = isBlind;
        this.hasDefectMoldy = hasDefectMoldy;
        this.hasDefectPhenolic = hasDefectPhenolic;
        this.hasDefectPotato = hasDefectPotato;
        this.score = score;
        this.isScoreCalculated = isScoreCalculated;
    }

    public UUID getUidAssessment() {
        return uidAssessment;
    }

    public void setUidAssessment(UUID uidAssessment) {
        this.uidAssessment = uidAssessment;
    }

    public Date getAssessmentDate() {
        return assessmentDate;
    }

    public void setAssessmentDate(Date assessmentDate) {
        this.assessmentDate = assessmentDate;
    }

    public String getAssessmentType() {
        return assessmentType;
    }

    public void setAssessmentType(String assessmentType) {
        this.assessmentType = assessmentType;
    }

    public boolean getIsBlind() {
        return isBlind;
    }

    public void setIsBlind(boolean isBlind) {
        this.isBlind = isBlind;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public boolean getHasDefectMoldy() {
        return hasDefectMoldy;
    }

    public void setHasDefectMoldy(boolean hasDefectMoldy) {
        this.hasDefectMoldy = hasDefectMoldy;
    }

    public boolean getHasDefectPhenolic() {
        return hasDefectPhenolic;
    }

    public void setHasDefectPhenolic(boolean hasDefectPhenolic) {
        this.hasDefectPhenolic = hasDefectPhenolic;
    }

    public boolean getHasDefectPotato() {
        return hasDefectPotato;
    }

    public void setHasDefectPotato(boolean hasDefectPotato) {
        this.hasDefectPotato = hasDefectPotato;
    }
    
    public int getNonUniformCups() {
        return nonUniformCups;
    }

    public void setNonUniformCups(int nonUniformCups) {
        this.nonUniformCups = nonUniformCups;
    }

    public int getDeffectiveCups() {
        return deffectiveCups;
    }

    public void setDeffectiveCups(int deffectiveCups) {
        this.deffectiveCups = deffectiveCups;
    }

    public BigDecimal getScore() {
        return score;
    }

    public void setScore(BigDecimal score) {
        this.score = score;
    }

    public boolean getIsScoreCalculated() {
        return isScoreCalculated;
    }

    public void setIsScoreCalculated(boolean isScoreCalculated) {
        this.isScoreCalculated = isScoreCalculated;
    }

    public CoffeeSample getUidSample() {
        return uidSample;
    }

    public void setUidSample(CoffeeSample uidSample) {
        this.uidSample = uidSample;
    }

    public Cupper getUidCupper() {
        return uidCupper;
    }

    public void setUidCupper(Cupper uidCupper) {
        this.uidCupper = uidCupper;
    }

    public CuppingSession getUidSession() {
        return uidSession;
    }

    public void setUidSession(CuppingSession uidSession) {
        this.uidSession = uidSession;
    }

    public Collection<AffectiveDefect> getAffectiveDefectCollection() {
        return affectiveDefectCollection;
    }

    public void setAffectiveDefectCollection(Collection<AffectiveDefect> affectiveDefectCollection) {
        this.affectiveDefectCollection = affectiveDefectCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (uidAssessment != null ? uidAssessment.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AssessmentAffective other)) {
            return false;
        }
        return (this.uidAssessment != null || other.uidAssessment == null) && (this.uidAssessment == null || this.uidAssessment.equals(other.uidAssessment));
    }

    @Override
    public String toString() {
        return "AssessmentAffective[ uidAssessment=" + uidAssessment + " ]";
    }


    
}
