package coffee.sca.repository.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;

/**
 *
 * @author Jaguilar
 */
@Schema(
    name = "Certifications",
    type = "object",
    description = "Information that is considered of value in the Importing/Exporting activities."
            + " For each of the certifications, separated fields allow to indicate wether the coffee"
            + "obtained it and a string field allow to include related information."
)
public class CertificationsDto {

    private UUID sampleId;
    private Boolean fourCAvailable;
    private String fourC;
    private Boolean fairTradeAvailable;
    private String fairTrade;
    private Boolean organicAvailable;
    private String organic;
    private Boolean rainForestAvailable;
    private String rainForest;
    @Schema(description = "Other less-known certification, verification schemes by private companies, geographical indications, etc.")
    private Boolean otherCertificationsAvailable;
    
    private String otherCertifications;

    public UUID getSampleId() {
        return sampleId;
    }

    public void setSampleId(UUID sampleId) {
        this.sampleId = sampleId;
    }

    public Boolean getFourCAvailable() {
        return fourCAvailable;
    }

    public void setFourCAvailable(Boolean fourCAvailable) {
        this.fourCAvailable = fourCAvailable;
    }

    public String getFourC() {
        return fourC;
    }

    public void setFourC(String fourC) {
        this.fourC = fourC;
    }

    public Boolean getFairTradeAvailable() {
        return fairTradeAvailable;
    }

    public void setFairTradeAvailable(Boolean fairTradeAvailable) {
        this.fairTradeAvailable = fairTradeAvailable;
    }

    public String getFairTrade() {
        return fairTrade;
    }

    public void setFairTrade(String fairTrade) {
        this.fairTrade = fairTrade;
    }

    public Boolean getOrganicAvailable() {
        return organicAvailable;
    }

    public void setOrganicAvailable(Boolean organicAvailable) {
        this.organicAvailable = organicAvailable;
    }

    public String getOrganic() {
        return organic;
    }

    public void setOrganic(String organic) {
        this.organic = organic;
    }

    public Boolean getRainForestAvailable() {
        return rainForestAvailable;
    }

    public void setRainForestAvailable(Boolean rainForestAvailable) {
        this.rainForestAvailable = rainForestAvailable;
    }

    public String getRainForest() {
        return rainForest;
    }

    public void setRainForest(String rainForest) {
        this.rainForest = rainForest;
    }

    public Boolean getOtherCertificationsAvailable() {
        return otherCertificationsAvailable;
    }

    public void setOtherCertificationsAvailable(Boolean otherCertificationsAvailable) {
        this.otherCertificationsAvailable = otherCertificationsAvailable;
    }

    public String getOtherCertifications() {
        return otherCertifications;
    }

    public void setOtherCertifications(String otherCertifications) {
        this.otherCertifications = otherCertifications;
    }
    
    
}
