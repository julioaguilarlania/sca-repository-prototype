package coffee.sca.repository.entities;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.UUID;
import org.springframework.util.StringUtils;

/**
 *
 * @author Jaguilar
 */
@Entity
@Table(name = "farming_information")
public class FarmingInformation {
    @Id
    @Column(name="uid_sample")
    private UUID sampleId;
    @Basic
    @Column(name="country_available")
    private Boolean countryAvailable;
    @Basic
    @Column(name="country")
    private String country;
    @Basic
    @Column(name="region_available")
    private Boolean regionAvailable;
    @Basic
    @Column(name="region")
    private String region;
    @Basic
    @Column(name="farm_coop_name_available")
    private Boolean farmNameAvailable;
    @Basic
    @Column(name="farm_coop_name")
    private String farmName;
    @Basic
    @Column(name="producer_name_available")
    private Boolean producerNameAvailable;
    @Basic
    @Column(name="producer_name")
    private String producerName;
    @Basic
    @Column(name="species_available")
    private Boolean speciesAvailable;
    @Basic
    @Column(name="species")
    private String species;
    @Basic
    @Column(name="varieties_available")
    private Boolean varietiesAvailable;
    @Basic
    @Column(name="varieties")
    private String varieties;
    @Basic
    @Column(name="harvest_date_available")
    private Boolean harvestDateAvailable;
    @Basic
    @Column(name="harvest_date")
    private LocalDate harvestDate;
    @Basic
    @Column(name="other_information_available")
    private Boolean otherInformationAvailable;
    @Basic
    @Column(name="other_information")
    private String otherInfo;

    public UUID getSampleId() {
        return sampleId;
    }

    public void setSampleId(UUID sampleId) {
        this.sampleId = sampleId;
    }

    public Boolean isCountryAvailable() {
        return countryAvailable;
    }

    public void setCountryAvailable(Boolean countryAvailable) {
        this.countryAvailable = countryAvailable;
    }

    
    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        if (StringUtils.hasText(country)) {
            this.setCountryAvailable(true);
        }
        this.country = country;
    }

    public Boolean isRegionAvailable() {
        return regionAvailable;
    }

    public void setRegionAvailable(Boolean regionAvailable) {
        this.regionAvailable = regionAvailable;
    }
    
    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public Boolean isFarmNameAvailable() {
        return farmNameAvailable;
    }

    public void setFarmNameAvailable(Boolean farmNameAvailable) {
        this.farmNameAvailable = farmNameAvailable;
    }

    public String getFarmName() {
        return farmName;
    }

    public void setFarmName(String farmName) {
        this.farmName = farmName;
    }

    public Boolean isProducerNameAvailable() {
        return producerNameAvailable;
    }

    public void setProducerNameAvailable(Boolean producerNameAvailable) {
        this.producerNameAvailable = producerNameAvailable;
    }

    public String getProducerName() {
        return producerName;
    }

    public void setProducerName(String producerName) {
        this.producerName = producerName;
    }

    public Boolean isSpeciesAvailable() {
        return speciesAvailable;
    }

    public void setSpeciesAvailable(Boolean speciesAvailable) {
        this.speciesAvailable = speciesAvailable;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public Boolean getVarietiesAvailable() {
        return varietiesAvailable;
    }

    public void setVarietiesAvailable(Boolean varietiesAvailable) {
        this.varietiesAvailable = varietiesAvailable;
    }
    
    public String getVarieties() {
        return varieties;
    }

    public void setVarieties(String varieties) {
        this.varieties = varieties;
    }

    public Boolean isHarvestDateAvailable() {
        return harvestDateAvailable;
    }

    public void setHarvestDateAvailable(Boolean harvestDateAvailable) {
        this.harvestDateAvailable = harvestDateAvailable;
    }

    public LocalDate getHarvestDate() {
        return harvestDate;
    }

    public void setHarvestDate(LocalDate harvestDate) {
        this.harvestDate = harvestDate;
    }

    public Boolean isOtherInformationAvailable() {
        return otherInformationAvailable;
    }

    public void setOtherInformationAvailable(Boolean otherInformationAvailable) {
        this.otherInformationAvailable = otherInformationAvailable;
    }

    public String getOtherInfo() {
        return otherInfo;
    }

    public void setOtherInfo(String otherInfo) {
        this.otherInfo = otherInfo;
    }
    
    
}
