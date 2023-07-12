package coffee.sca.repository.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.Collection;
import java.util.Date;

/**
 *
 * @author jaguilar
 */
@Schema(
        name = "Coffee Sample",
        description = "Coffee sample that was evaluated",
        type = "object"
)
public class CoffeeSampleDto {
    @Schema(description = "Unique identifier of the sample within the context of the cupping session."
            + " It might bear no conection to a unique identifier within the app.")
    private String id;
    private Date sampleDate;
    private String sampleNumber;
    private String sampleIdentifier;
    private String sampleWeight;
    private String sampleType;
    private String sampleDescription;
    private String producerName;
    private String producerInfo;
    private Object extendedInformation;
    private String varieties;
    private FarmDto farm;
    private String origin;
    private CoffeeLotDto lot;
    
    
    //TODO: MAP
    //private Collection<CoffeeProcessing> coffeeProcessingCollection;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Date getSampleDate() {
        return sampleDate;
    }

    public void setSampleDate(Date sampleDate) {
        this.sampleDate = sampleDate;
    }

    public String getSampleNumber() {
        return sampleNumber;
    }

    public void setSampleNumber(String sampleNumber) {
        this.sampleNumber = sampleNumber;
    }

    public String getSampleIdentifier() {
        return sampleIdentifier;
    }

    public void setSampleIdentifier(String sampleIdentifier) {
        this.sampleIdentifier = sampleIdentifier;
    }

    public String getSampleWeight() {
        return sampleWeight;
    }

    public void setSampleWeight(String sampleWeight) {
        this.sampleWeight = sampleWeight;
    }

    public String getSampleType() {
        return sampleType;
    }

    public void setSampleType(String sampleType) {
        this.sampleType = sampleType;
    }

    public String getSampleDescription() {
        return sampleDescription;
    }

    public void setSampleDescription(String sampleDescription) {
        this.sampleDescription = sampleDescription;
    }

    public String getProducerName() {
        return producerName;
    }

    public void setProducerName(String producerName) {
        this.producerName = producerName;
    }

    public String getProducerInfo() {
        return producerInfo;
    }

    public void setProducerInfo(String producerInfo) {
        this.producerInfo = producerInfo;
    }

    public Object getExtendedInformation() {
        return extendedInformation;
    }

    public void setExtendedInformation(Object extendedInformation) {
        this.extendedInformation = extendedInformation;
    }

    public String getVarieties() {
        return varieties;
    }

    public void setVarieties(String varieties) {
        this.varieties = varieties;
    }

    public FarmDto getFarm() {
        return farm;
    }

    public void setFarm(FarmDto farm) {
        this.farm = farm;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public CoffeeLotDto getLot() {
        return lot;
    }

    public void setLot(CoffeeLotDto lot) {
        this.lot = lot;
    }
}
