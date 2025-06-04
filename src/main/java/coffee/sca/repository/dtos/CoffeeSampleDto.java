package coffee.sca.repository.dtos;

import com.fasterxml.jackson.databind.JsonNode;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author jaguilar
 */
@Schema(
        name = "Coffee Sample",
        description = "Coffee sample that was evaluated",
        type = "object",
        requiredProperties = {"id"}
)
public class CoffeeSampleDto {
    @Schema(description = "Unique identifier of the sample within the context of the cupping session."
            + " It might bear no conection to a unique identifier within the app.")
    private String id;
    @Schema(description = "Date when the sample was taken.")
    private Date date;
    @Schema(description = "Description used in blind tastings")
    private String identifier;
    private String weight;
    private String type;
    private String description;
    private String producerName;
    private String producerInfo;
    @Schema(description="Measured as a number from 1 to 15 with one decimal figure.")
    private BigDecimal roastLevel;
    @Schema(description = "Any extra information that might be submitted. Any JSON structure can be submitted.")
    private JsonNode extendedInformation;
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

    public BigDecimal getRoastLevel() {
        return roastLevel;
    }

    @Schema(description="Number between 1 and 15 with an optional digit after the decimal point.")
    public void setRoastLevel(BigDecimal roastLevel) {
        this.roastLevel = roastLevel;
    }
    
    public JsonNode getExtendedInformation() {
        return extendedInformation;
    }

    public void setExtendedInformation(JsonNode extendedInformation) {
        this.extendedInformation = extendedInformation;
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
