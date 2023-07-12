package coffee.sca.repository.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

/**
 *
 * @author jaguilar
 */
@Schema(
        name = "Farm",
        description = "Coffee farm",
        type = "object"
)
public class FarmDto {
    private String farmName;
    private String locationRegion;
    private BigDecimal gpsLatitude;
    private BigDecimal gpsLongitude;

    public String getFarmName() {
        return farmName;
    }

    public void setFarmName(String farmName) {
        this.farmName = farmName;
    }

    public String getLocationRegion() {
        return locationRegion;
    }

    public void setLocationRegion(String locationRegion) {
        this.locationRegion = locationRegion;
    }

    public BigDecimal getGpsLatitude() {
        return gpsLatitude;
    }

    public void setGpsLatitude(BigDecimal gpsLatitude) {
        this.gpsLatitude = gpsLatitude;
    }

    public BigDecimal getGpsLongitude() {
        return gpsLongitude;
    }

    public void setGpsLongitude(BigDecimal gpsLongitude) {
        this.gpsLongitude = gpsLongitude;
    }
    
    
}
