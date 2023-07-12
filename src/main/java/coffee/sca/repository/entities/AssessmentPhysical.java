/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package coffee.sca.repository.entities;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.util.UUID;

/**
 *
 * @author JulioAguilar
 */
@Entity
@Table(name = "assessment_physical")
@NamedQueries({
    @NamedQuery(name = "AssessmentPhysical.findAll", query = "SELECT a FROM AssessmentPhysical a")})
public class AssessmentPhysical implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "uid_assessment")
    private UUID uidAssessment;
    @Basic(optional = false)
    @Column(name = "assessment_date")
    @Temporal(TemporalType.DATE)
    private Date assessmentDate;
    @Basic(optional = false)
    @Column(name = "assessment_type")
    private String assessmentType;
    @Basic(optional = false)
    @Column(name = "is_blind")
    private boolean isBlind;
    @Column(name = "purpose")
    private String purpose;
    @Column(name = "coffee_color")
    private String coffeeColor;
    @Column(name = "appearence")
    private String appearence;
    @Column(name = "description")
    private String description;
    @Column(name = "bean_size")
    private String beanSize;
    @Column(name = "moisture_percentage")
    private String moisturePercentage;
    @Column(name = "chemical_description")
    private String chemicalDescription;
    @Column(name = "water_activity")
    private String waterActivity;
    @JoinColumn(name = "uid_sample", referencedColumnName = "uid_sample")
    @ManyToOne(optional = false)
    private CoffeeSample uidSample;
    @JoinColumn(name = "uid_cupper", referencedColumnName = "uid_cupper")
    @ManyToOne(optional = false)
    private Cupper uidCupper;
    @JoinColumn(name = "uid_session", referencedColumnName = "uid_session")
    @ManyToOne
    private CuppingSession uidSession;

    public AssessmentPhysical() {
    }

    public AssessmentPhysical(UUID uidAssessment) {
        this.uidAssessment = uidAssessment;
    }

    public AssessmentPhysical(UUID uidAssessment, Date assessmentDate, String assessmentType, boolean isBlind) {
        this.uidAssessment = uidAssessment;
        this.assessmentDate = assessmentDate;
        this.assessmentType = assessmentType;
        this.isBlind = isBlind;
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

    public String getCoffeeColor() {
        return coffeeColor;
    }

    public void setCoffeeColor(String coffeeColor) {
        this.coffeeColor = coffeeColor;
    }

    public String getAppearence() {
        return appearence;
    }

    public void setAppearence(String appearence) {
        this.appearence = appearence;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getBeanSize() {
        return beanSize;
    }

    public void setBeanSize(String beanSize) {
        this.beanSize = beanSize;
    }

    public String getMoisturePercentage() {
        return moisturePercentage;
    }

    public void setMoisturePercentage(String moisturePercentage) {
        this.moisturePercentage = moisturePercentage;
    }

    public String getChemicalDescription() {
        return chemicalDescription;
    }

    public void setChemicalDescription(String chemicalDescription) {
        this.chemicalDescription = chemicalDescription;
    }

    public String getWaterActivity() {
        return waterActivity;
    }

    public void setWaterActivity(String waterActivity) {
        this.waterActivity = waterActivity;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (uidAssessment != null ? uidAssessment.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AssessmentPhysical)) {
            return false;
        }
        AssessmentPhysical other = (AssessmentPhysical) object;
        if ((this.uidAssessment == null && other.uidAssessment != null) || (this.uidAssessment != null && !this.uidAssessment.equals(other.uidAssessment))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "coffee.sca.repository.entities.AssessmentPhysical[ uidAssessment=" + uidAssessment + " ]";
    }
    
}
