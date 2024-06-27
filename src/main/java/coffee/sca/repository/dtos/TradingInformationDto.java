package coffee.sca.repository.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;

/**
 *
 * @author Jaguilar
 */
@Schema(
    name = "Trading Information",
    type = "object",
    description = "Information that is considered of value in the Importing/Exporting activities."
)
public class TradingInformationDto {
    private UUID sampleId;
    private String sizeGrade;
    private String otherGrade;
    @Schema(description = "Identifier provided by the International Coffee Organization.")
    private String ICOmark;
    @Schema(description = "Information related to the trading process, like"
            + " Trading model, prices, etc.")
    private String otherInfo;

    public UUID getSampleId() {
        return sampleId;
    }

    public void setSampleId(UUID sampleId) {
        this.sampleId = sampleId;
    }

    public String getSizeGrade() {
        return sizeGrade;
    }

    public void setSizeGrade(String sizeGrade) {
        this.sizeGrade = sizeGrade;
    }

    public String getOtherGrade() {
        return otherGrade;
    }

    public void setOtherGrade(String otherGrade) {
        this.otherGrade = otherGrade;
    }

    public String getICOmark() {
        return ICOmark;
    }

    public void setICOmark(String ICOmark) {
        this.ICOmark = ICOmark;
    }

    public String getOtherInfo() {
        return otherInfo;
    }

    public void setOtherInfo(String otherInfo) {
        this.otherInfo = otherInfo;
    }
    
    
}
