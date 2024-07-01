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
class AssessmentExtrinsicSectionDto {
    private FarmingInformationDto farmingInfo;
    private ProcessingInformationDto processingInfo;
    private TradingInformationDto tradingInfo;
    private CertificationsDto certifications;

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
