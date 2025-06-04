package coffee.sca.repository.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 *
 * @author jaguilar
 */
@Schema(
        name = "Assessment Extrinsic Section",
        description = "Extrinsic section of the Assessment",
        type = "object",
        requiredProperties = {}
)
public class AssessmentExtrinsicSectionDto {
    
    private FarmDto farm;
    private CoffeeLotDto coffeeLot;
    private OriginDto origin;

    private FarmingInformationDto farmingInfo;
    private ProcessingInformationDto processingInfo;
    private TradingInformationDto tradingInfo;
    private CertificationsDto certifications;

    public FarmDto getFarm() {
        return farm;
    }

    public void setFarm(FarmDto farm) {
        this.farm = farm;
    }

    public CoffeeLotDto getCoffeeLot() {
        return coffeeLot;
    }

    public void setCoffeeLot(CoffeeLotDto coffeeLot) {
        this.coffeeLot = coffeeLot;
    }

    public OriginDto getOrigin() {
        return origin;
    }

    public void setOrigin(OriginDto origin) {
        this.origin = origin;
    }

    
    
    public FarmingInformationDto getFarmingInfo() {
        return farmingInfo;
    }

    public void setFarmingInfo(FarmingInformationDto farmingInfo) {
        this.farmingInfo = farmingInfo;
    }

    public ProcessingInformationDto getProcessingInfo() {
        return processingInfo;
    }

    public void setProcessingInfo(ProcessingInformationDto preocessingInfo) {
        this.processingInfo = preocessingInfo;
    }

    public TradingInformationDto getTradingInfo() {
        return tradingInfo;
    }

    public void setTradingInfo(TradingInformationDto tradingInfo) {
        this.tradingInfo = tradingInfo;
    }

    public CertificationsDto getCertifications() {
        return certifications;
    }

    public void setCertifications(CertificationsDto certifications) {
        this.certifications = certifications;
    }
    
    
}
