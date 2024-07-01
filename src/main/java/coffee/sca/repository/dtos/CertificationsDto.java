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

    @Schema(description = "Is the coffee 4C certified")
    private Boolean fourCAvailable;
    @Schema(description = "Known information about the 4C certification (Number, date, etc.)")
    private String fourC;
    @Schema(description = "Is the coffee certified as Fairtrade")
    private Boolean fairTradeAvailable;
    @Schema(description = "Any known information about the Fairtrade certification of this coffee (Id, date, validity, etc.)")
    private String fairTrade;
    @Schema(description = "Is the coffee certified as Organic")
    private Boolean organicAvailable;
    @Schema(description = "Any known information about the Organic certificacion (Id, date, etc.)")
    private String organic;
    @Schema(description = "Is the coffee certified by the Rainforest Alliance")
    private Boolean rainForestAvailable;
    @Schema(description = "Any extra information about the Rainforest certification (Id, date, etc.)")
    private String rainForest;
    @Schema(description = "Other certifications, verification schemes by private companies, geographical indications, etc.")
    private Boolean otherCertificationsAvailable;
    @Schema(description = "Information about other certifications (Name, entity, date)")
    private String otherCertifications;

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
