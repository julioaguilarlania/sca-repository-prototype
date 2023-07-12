package coffee.sca.repository.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.Date;

/**
 *
 * @author jaguilar
 */
@Schema(
        name = "Coffee Lot",
        description = "Lot from where a sample was taken.",
        type = "object"
)
public class CoffeeLotDto {
    private String lotDescription;
    private String lotWeight;
    private Date exportDate;
    private String icoNumber;
    private String slicNumber;
    private String numberBags;
    private String bagWeight;
    private String packagingMaterial;    

    public String getLotDescription() {
        return lotDescription;
    }

    public void setLotDescription(String lotDescription) {
        this.lotDescription = lotDescription;
    }

    public String getLotWeight() {
        return lotWeight;
    }

    public void setLotWeight(String lotWeight) {
        this.lotWeight = lotWeight;
    }

    public Date getExportDate() {
        return exportDate;
    }

    public void setExportDate(Date exportDate) {
        this.exportDate = exportDate;
    }

    public String getIcoNumber() {
        return icoNumber;
    }

    public void setIcoNumber(String icoNumber) {
        this.icoNumber = icoNumber;
    }

    public String getSlicNumber() {
        return slicNumber;
    }

    public void setSlicNumber(String slicNumber) {
        this.slicNumber = slicNumber;
    }

    public String getNumberBags() {
        return numberBags;
    }

    public void setNumberBags(String numberBags) {
        this.numberBags = numberBags;
    }

    public String getBagWeight() {
        return bagWeight;
    }

    public void setBagWeight(String bagWeight) {
        this.bagWeight = bagWeight;
    }

    public String getPackagingMaterial() {
        return packagingMaterial;
    }

    public void setPackagingMaterial(String packagingMaterial) {
        this.packagingMaterial = packagingMaterial;
    }
    
    
}
