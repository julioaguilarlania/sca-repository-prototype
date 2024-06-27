package coffee.sca.repository.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;
import java.util.UUID;

/**
 *
 * @author Jaguilar
 */
@Schema(
    name = "Farming Information",
    type = "object",
    description = "All the information related to the planting, tending and harvesting process"
)
public class FarmingInformationDto {
    private UUID sampleId;
    private String country;
    private String region;
    private String farmName;
    private String producerName;
    private String species;
    private String varieties;
    private LocalDate harvestDate;
    @Schema(description="Related information as:"
            + " Geographical data (altitude, latitude, longitud, GPS coordinates,...),"
            + " Botanical, cultivation or picking information (Pruning, fertilizing, shading, growing conditions, harvesting approach)")
    private String otherInfo;

    public UUID getSampleId() {
        return sampleId;
    }

    public void setSampleId(UUID sampleId) {
        this.sampleId = sampleId;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getFarmName() {
        return farmName;
    }

    public void setFarmName(String farmName) {
        this.farmName = farmName;
    }

    public String getProducerName() {
        return producerName;
    }

    public void setProducerName(String producerName) {
        this.producerName = producerName;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public String getVarieties() {
        return varieties;
    }

    public void setVarieties(String varieties) {
        this.varieties = varieties;
    }

    public LocalDate getHarvestDate() {
        return harvestDate;
    }

    public void setHarvestDate(LocalDate harvestDate) {
        this.harvestDate = harvestDate;
    }

    public String getOtherInfo() {
        return otherInfo;
    }

    public void setOtherInfo(String otherInfo) {
        this.otherInfo = otherInfo;
    }
    
    
}
