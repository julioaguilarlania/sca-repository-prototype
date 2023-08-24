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
    private FarmDto farm;
    private CoffeeLotDto coffeeLot;
    private OriginDto origin;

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
    
    
}
