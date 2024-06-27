package coffee.sca.repository.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;

/**
 *
 * @author Jaguilar
 */
@Schema(
    name = "Processing Information",
    type = "object",
    description = "Essential processes applied and corresponding processors."
)
public class ProcessingInformationDto {

    private UUID sampleId;
    private String wetMillName;
    private String dryMillName;
    private String otherProcessorsInfo;
    private String washProcess;
    private String naturalProcess;
    @Schema(description="Among the information that could be included here are:"
            + " other process types (fruit-dried, mucilage-dried, parchment-dried, seed-dried, etc.),"
            + " fermentation types (Lactic, Anaerobic, Carbonic maceration, etc.)"
            + " and additions to the process(Microbial starters, fermentation adjunts, flavoring agents, etc.)")
    private String otherProcessInfo;

    public UUID getSampleId() {
        return sampleId;
    }

    public void setSampleId(UUID sampleId) {
        this.sampleId = sampleId;
    }

    public String getWetMillName() {
        return wetMillName;
    }

    public void setWetMillName(String wetMillName) {
        this.wetMillName = wetMillName;
    }

    public String getDryMillName() {
        return dryMillName;
    }

    public void setDryMillName(String dryMillName) {
        this.dryMillName = dryMillName;
    }

    public String getOtherProcessorsInfo() {
        return otherProcessorsInfo;
    }

    public void setOtherProcessorsInfo(String otherProcessorsInfo) {
        this.otherProcessorsInfo = otherProcessorsInfo;
    }

    public String getWashProcess() {
        return washProcess;
    }

    public void setWashProcess(String washProcess) {
        this.washProcess = washProcess;
    }

    public String getNaturalProcess() {
        return naturalProcess;
    }

    public void setNaturalProcess(String naturalProcess) {
        this.naturalProcess = naturalProcess;
    }

    public String getOtherProcessInfo() {
        return otherProcessInfo;
    }

    public void setOtherProcessInfo(String otherProcessInfo) {
        this.otherProcessInfo = otherProcessInfo;
    }
    
    
}
