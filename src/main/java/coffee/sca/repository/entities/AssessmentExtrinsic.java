package coffee.sca.repository.entities;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.Transient;
import java.util.UUID;

/**
 *
 * @author JulioAguilar
 */
@Entity
@Table(name = "assessment_extrinsic")
public class AssessmentExtrinsic implements Serializable {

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
    @Column(name = "additional_info")
    private String additionalInfo;
    @JoinColumn(name = "uid_sample", referencedColumnName = "uid_sample")
    @ManyToOne(optional = false)
    private CoffeeSample uidSample;
    @JoinColumn(name = "uid_cupper", referencedColumnName = "uid_cupper")
    @ManyToOne(optional = false)
    private Cupper uidCupper;
    @JoinColumn(name = "uid_session", referencedColumnName = "uid_session")
    @ManyToOne
    private CuppingSession uidSession;
    
        // V1 properties
    
    
    // V2 properties
    @Transient
    private Certifications certifications;
    @Transient
    private FarmingInformation farmingInfo;
    @Transient
    private ProcessingInformation processingInfo;
    @Transient
    private TradingInformation tradingInfo;
    



    public AssessmentExtrinsic() {
    }

    public AssessmentExtrinsic(UUID uidAssessment) {
        this.uidAssessment = uidAssessment;
    }

    public AssessmentExtrinsic(UUID uidAssessment, Date assessmentDate, String assessmentType, boolean isBlind) {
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

    public String getAdditionalInfo() {
        return additionalInfo;
    }

    public void setAdditionalInfo(String additionalInfo) {
        this.additionalInfo = additionalInfo;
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

    public Certifications getCertifications() {
        return certifications;
    }

    public void setCertifications(Certifications certifications) {
        this.certifications = certifications;
    }

    public FarmingInformation getFarmingInfo() {
        return farmingInfo;
    }

    public void setFarmingInfo(FarmingInformation farmingInfo) {
        this.farmingInfo = farmingInfo;
    }

    public ProcessingInformation getProcessingInfo() {
        return processingInfo;
    }

    public void setProcessingInfo(ProcessingInformation processingInfo) {
        this.processingInfo = processingInfo;
    }

    public TradingInformation getTradingInfo() {
        return tradingInfo;
    }

    public void setTradingInfo(TradingInformation tradingInfo) {
        this.tradingInfo = tradingInfo;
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
        if (!(object instanceof AssessmentExtrinsic)) {
            return false;
        }
        AssessmentExtrinsic other = (AssessmentExtrinsic) object;
        if ((this.uidAssessment == null && other.uidAssessment != null) || (this.uidAssessment != null && !this.uidAssessment.equals(other.uidAssessment))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "coffee.sca.repository.entities.AssessmentExtrinsic[ uidAssessment=" + uidAssessment + " ]";
    }
    
}
