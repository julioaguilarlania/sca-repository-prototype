package coffee.sca.repository.dtos;

import com.fasterxml.jackson.databind.JsonNode;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.Date;

/**
 *
 * @author jaguilar
 */
@Schema(
        name = "Coffee Sample",
        description = "Coffee sample that was evaluated",
        type = "object",
        requiredProperties = {"identifier"}
)
public class CoffeeSampleDto {
    @Schema(description = "Unique identifier of the sample within the context of the cupping session."
            + " It might bear no conection to a unique identifier within the app.")
    private String id;
    private Date date;
    private String number;
    private String identifier;
    private String weight;
    private String type;
    private String description;
    private String producerName;
    private String producerInfo;
    private JsonNode extendedInformation;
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

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public String getWeight() {
        return weight;
    }

    public void setWeight(String weight) {
        this.weight = weight;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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

    public JsonNode getExtendedInformation() {
        return extendedInformation;
    }

    public void setExtendedInformation(JsonNode extendedInformation) {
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
