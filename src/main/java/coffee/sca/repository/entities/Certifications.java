package coffee.sca.repository.entities;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;

/**
 *
 * @author Jaguilar
 */
@Entity
@Table(name="certifications")
public class Certifications {

    @Id
    @Column(name="uid_sample")
    private UUID sampleId;
    @Basic
    @Column(name="four_c")
    private Boolean fourC;
    @Basic
    @Column(name="four_c_description")
    private String fourCDetails;
    @Basic
    @Column(name="fair_trade")
    private Boolean fairTrade;
    @Basic
    @Column(name="fair_trade_description")
    private String fairTradeDetails;
    @Basic
    @Column(name="organic")
    private Boolean organic;
    @Basic
    @Column(name="organic_description")
    private String organicDetails;
    @Basic
    @Column(name="rainforest")
    private Boolean rainforest;
    @Basic
    @Column(name="rainforest_description")
    private String rainforestDetails;
    @Basic
    @Column(name="other_certifications")
    private Boolean otherCertifications;
    @Basic
    @Column(name="other_certifications_description")
    private String otherCertificationsDetails;

    public UUID getSampleId() {
        return sampleId;
    }

    public void setSampleId(UUID sampleId) {
        this.sampleId = sampleId;
    }

    public Boolean getFourC() {
        return fourC;
    }

    public void setFourC(Boolean fourC) {
        this.fourC = fourC;
    }

    public String getFourCDetails() {
        return fourCDetails;
    }

    public void setFourCDetails(String fourCDetails) {
        this.fourCDetails = fourCDetails;
    }

    public Boolean getFairTrade() {
        return fairTrade;
    }

    public void setFairTrade(Boolean fairTrade) {
        this.fairTrade = fairTrade;
    }

    public String getFairTradeDetails() {
        return fairTradeDetails;
    }

    public void setFairTradeDetails(String fairTradeDetails) {
        this.fairTradeDetails = fairTradeDetails;
    }

    public Boolean isOrganic() {
        return organic;
    }

    public void setOrganic(Boolean organic) {
        this.organic = organic;
    }

    public String getOrganicDetails() {
        return organicDetails;
    }

    public void setOrganicDetails(String organicDetails) {
        this.organicDetails = organicDetails;
    }

    public Boolean getRainforest() {
        return rainforest;
    }

    public void setRainforest(Boolean rainforest) {
        this.rainforest = rainforest;
    }

    public String getRainforestDetails() {
        return rainforestDetails;
    }

    public void setRainforestDetails(String rainforestDetails) {
        this.rainforestDetails = rainforestDetails;
    }

    public Boolean getOtherCertifications() {
        return otherCertifications;
    }

    public void setOtherCertifications(Boolean otherCertifications) {
        this.otherCertifications = otherCertifications;
    }

    public String getOtherCertificationsDetails() {
        return otherCertificationsDetails;
    }

    public void setOtherCertificationsDetails(String otherCertificationsDetails) {
        this.otherCertificationsDetails = otherCertificationsDetails;
    }
    
    
}
