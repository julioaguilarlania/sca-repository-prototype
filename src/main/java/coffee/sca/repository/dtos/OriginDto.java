package coffee.sca.repository.dtos;

import java.io.Serializable;

/**
 *
 * @author JulioAguilar
 */
public class OriginDto implements Serializable {

    private static final long serialVersionUID = 1L;
    private String region;
    private String country;

    public OriginDto() {
    }


    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
    
}
