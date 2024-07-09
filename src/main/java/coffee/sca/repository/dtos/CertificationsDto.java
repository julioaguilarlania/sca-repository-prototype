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
    private Boolean fourC;
    @Schema(description = "Known information about the 4C certification (Number, date, etc.)")
    private String fourCDetails;
    @Schema(description = "Is the coffee certified as Fairtrade")
    private Boolean fairTrade;
    @Schema(description = "Any known information about the Fairtrade certification of this coffee (Id, date, validity, etc.)")
    private String fairTradeDetails;
    @Schema(description = "Is the coffee certified as Organic")
    private Boolean organic;
    @Schema(description = "Any known information about the Organic certificacion (Id, date, etc.)")
    private String organicDetails;
    @Schema(description = "Is the coffee certified by the Rainforest Alliance")
    private Boolean rainForest;
    @Schema(description = "Any extra information about the Rainforest certification (Id, date, etc.)")
    private String rainForestDetails;
    @Schema(description = "Other certifications, verification schemes by private companies, geographical indications, etc.")
    private Boolean otherCertifications;
    @Schema(description = "Information about other certifications (Name, entity, date)")
    private String otherCertificationsDetails;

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

    public Boolean getOrganic() {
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

    public Boolean getRainForest() {
        return rainForest;
    }

    public void setRainForest(Boolean rainForest) {
        this.rainForest = rainForest;
    }

    public String getRainForestDetails() {
        return rainForestDetails;
    }

    public void setRainForestDetails(String rainForestDetails) {
        this.rainForestDetails = rainForestDetails;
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
