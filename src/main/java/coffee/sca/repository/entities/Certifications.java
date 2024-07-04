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
    private UUID sampleId;
    @Basic
    @Column(name="four_c")
    private Boolean fourC;
    @Basic
    @Column(name="four_c_description")
    private String fourCDescription;
    @Basic
    @Column(name="fair_trade")
    private Boolean fairTrade;
    @Basic
    @Column(name="fair_trade_description")
    private String fairTradeDescription;
    @Basic
    @Column(name="organic")
    private Boolean organic;
    @Basic
    @Column(name="organic_description")
    private String organicDescription;
    @Basic
    @Column(name="rainforest")
    private Boolean rainforest;
    @Basic
    @Column(name="rainforest_description")
    private String rainforestDescription;
    @Basic
    @Column(name="other_certifications")
    private Boolean otherCertifications;
    @Basic
    @Column(name="other_certifications_description")
    private String otherCertificationsDescriptions;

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

    public String getFourCDescription() {
        return fourCDescription;
    }

    public void setFourCDescription(String fourCDescription) {
        this.fourCDescription = fourCDescription;
    }

    public Boolean getFairTrade() {
        return fairTrade;
    }

    public void setFairTrade(Boolean fairTrade) {
        this.fairTrade = fairTrade;
    }

    public String getFairTradeDescription() {
        return fairTradeDescription;
    }

    public void setFairTradeDescription(String fairTradeDescription) {
        this.fairTradeDescription = fairTradeDescription;
    }

    public Boolean isOrganic() {
        return organic;
    }

    public void setOrganic(Boolean organic) {
        this.organic = organic;
    }

    public String getOrganicDescription() {
        return organicDescription;
    }

    public void setOrganicDescription(String organicDescription) {
        this.organicDescription = organicDescription;
    }

    public Boolean getRainforest() {
        return rainforest;
    }

    public void setRainforest(Boolean rainforest) {
        this.rainforest = rainforest;
    }

    public String getRainforestDescription() {
        return rainforestDescription;
    }

    public void setRainforestDescription(String rainforestDescription) {
        this.rainforestDescription = rainforestDescription;
    }

    public Boolean getOtherCertifications() {
        return otherCertifications;
    }

    public void setOtherCertifications(Boolean otherCertifications) {
        this.otherCertifications = otherCertifications;
    }

    public String getOtherCertificationsDescriptions() {
        return otherCertificationsDescriptions;
    }

    public void setOtherCertificationsDescriptions(String otherCertificationsDescriptions) {
        this.otherCertificationsDescriptions = otherCertificationsDescriptions;
    }
    
    
}
