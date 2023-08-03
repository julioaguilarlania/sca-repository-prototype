package coffee.sca.repository.dtos;

import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author jaguilar
 */
public class AssessmentAffectiveSectionDto {
    private boolean hasDefectMoldy;
    private boolean hasDefectPhenolic;
    private boolean hasDefectPotato;
    private BigDecimal score;
    private boolean isScoreCalculated;
    private List<AffectiveValueDto> values;

    public boolean isHasDefectMoldy() {
        return hasDefectMoldy;
    }

    public void setHasDefectMoldy(boolean hasDefectMoldy) {
        this.hasDefectMoldy = hasDefectMoldy;
    }

    public boolean isHasDefectPhenolic() {
        return hasDefectPhenolic;
    }

    public void setHasDefectPhenolic(boolean hasDefectPhenolic) {
        this.hasDefectPhenolic = hasDefectPhenolic;
    }

    public boolean isHasDefectPotato() {
        return hasDefectPotato;
    }

    public void setHasDefectPotato(boolean hasDefectPotato) {
        this.hasDefectPotato = hasDefectPotato;
    }

    public BigDecimal getScore() {
        return score;
    }

    public void setScore(BigDecimal score) {
        this.score = score;
    }

    public boolean isIsScoreCalculated() {
        return isScoreCalculated;
    }

    public void setIsScoreCalculated(boolean isScoreCalculated) {
        this.isScoreCalculated = isScoreCalculated;
    }

    public List<AffectiveValueDto> getValues() {
        return values;
    }

    public void setValues(List<AffectiveValueDto> values) {
        this.values = values;
    }

    
    
}
