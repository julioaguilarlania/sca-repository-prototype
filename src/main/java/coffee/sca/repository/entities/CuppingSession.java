/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package coffee.sca.repository.entities;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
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
@Table(name = "cupping_session")
@NamedQueries({
    @NamedQuery(name = "CuppingSession.findAll", query = "SELECT c FROM CuppingSession c")})
public class CuppingSession implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "uid_session")
    private UUID uidSession;
    @Column(name = "session_date")
    @Temporal(TemporalType.DATE)
    private Date sessionDate;
    @Column(name = "session_number")
    private String sessionNumber;
    @Column(name = "session_notes")
    private String sessionNotes;
    @Column(name = "cup_description")
    private String cupDescription;
    @JoinColumn(name = "dataprovider_id", referencedColumnName = "dataprovider_id")
    @ManyToOne(optional = false)
    private SourceDataProvider dataproviderId;
    @OneToMany(mappedBy = "uidSession")
    private Collection<AssessmentExtrinsic> assessmentExtrinsicCollection;
    @OneToMany(mappedBy = "uidSession")
    private Collection<AssessmentDescriptive> assessmentDescriptiveCollection;
    @OneToMany(mappedBy = "uidSession")
    private Collection<AssessmentAffective> assessmentAffectiveCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "uidSession")
    private Collection<CoffeeSample> coffeeSampleCollection;
    @OneToMany(mappedBy = "uidSession")
    private Collection<AssessmentPhysical> assessmentPhysicalCollection;

    public CuppingSession() {
    }

    public CuppingSession(UUID uidSession) {
        this.uidSession = uidSession;
    }

    public UUID getUidSession() {
        return uidSession;
    }

    public void setUidSession(UUID uidSession) {
        this.uidSession = uidSession;
    }

    public Date getSessionDate() {
        return sessionDate;
    }

    public void setSessionDate(Date sessionDate) {
        this.sessionDate = sessionDate;
    }

    public String getSessionNumber() {
        return sessionNumber;
    }

    public void setSessionNumber(String sessionNumber) {
        this.sessionNumber = sessionNumber;
    }

    public String getSessionNotes() {
        return sessionNotes;
    }

    public void setSessionNotes(String sessionNotes) {
        this.sessionNotes = sessionNotes;
    }

    public String getCupDescription() {
        return cupDescription;
    }

    public void setCupDescription(String cupDescription) {
        this.cupDescription = cupDescription;
    }

    public SourceDataProvider getDataproviderId() {
        return dataproviderId;
    }

    public void setDataproviderId(SourceDataProvider dataproviderId) {
        this.dataproviderId = dataproviderId;
    }

    public Collection<AssessmentExtrinsic> getAssessmentExtrinsicCollection() {
        return assessmentExtrinsicCollection;
    }

    public void setAssessmentExtrinsicCollection(Collection<AssessmentExtrinsic> assessmentExtrinsicCollection) {
        this.assessmentExtrinsicCollection = assessmentExtrinsicCollection;
    }

    public Collection<AssessmentDescriptive> getAssessmentDescriptiveCollection() {
        return assessmentDescriptiveCollection;
    }

    public void setAssessmentDescriptiveCollection(Collection<AssessmentDescriptive> assessmentDescriptiveCollection) {
        this.assessmentDescriptiveCollection = assessmentDescriptiveCollection;
    }

    public Collection<AssessmentAffective> getAssessmentAffectiveCollection() {
        return assessmentAffectiveCollection;
    }

    public void setAssessmentAffectiveCollection(Collection<AssessmentAffective> assessmentAffectiveCollection) {
        this.assessmentAffectiveCollection = assessmentAffectiveCollection;
    }

    public Collection<CoffeeSample> getCoffeeSampleCollection() {
        return coffeeSampleCollection;
    }

    public void setCoffeeSampleCollection(Collection<CoffeeSample> coffeeSampleCollection) {
        this.coffeeSampleCollection = coffeeSampleCollection;
    }

    public Collection<AssessmentPhysical> getAssessmentPhysicalCollection() {
        return assessmentPhysicalCollection;
    }

    public void setAssessmentPhysicalCollection(Collection<AssessmentPhysical> assessmentPhysicalCollection) {
        this.assessmentPhysicalCollection = assessmentPhysicalCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (uidSession != null ? uidSession.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CuppingSession)) {
            return false;
        }
        CuppingSession other = (CuppingSession) object;
        if ((this.uidSession == null && other.uidSession != null) || (this.uidSession != null && !this.uidSession.equals(other.uidSession))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "coffee.sca.repository.entities.CuppingSession[ uidSession=" + uidSession + " ]";
    }
    
}
