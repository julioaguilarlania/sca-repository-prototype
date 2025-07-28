package coffee.sca.repository.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author jaguilar
 */
@Schema(
        name = "Assessment Affective Section",
        type = "object",
        description = "Affective section of a coffee sample assessment"
)
public class AssessmentAffectiveSectionDto {
    private Boolean hasDefectMoldy;
    private Boolean hasDefectPhenolic;
    private Boolean hasDefectPotato;
    private int nonUniformCups;
    private int deffectiveCups;
    private BigDecimal score;
    private Boolean isScoreCalculated;
    private List<AffectiveValueDto> values;

    public boolean hasValidData() {
        boolean hasValues = false;
        if (values != null) {
            for (int ii = 0; ii < values.size(); ii++) {
                AffectiveValueDto value = values.get(ii);
                if (value.getImpressionOfQuality() != null) {
                    int ioq = value.getImpressionOfQuality();
                    if (ioq >= 1 && ioq <=15) { 
                        hasValues = true;
                        continue;
                    }
                    else {
                        values.set(ii, null);
                    }
                }
            }
            hasValues = hasValues || values.stream().anyMatch(Objects::nonNull);
        }
        return hasValues ||
                hasDefectMoldy != null ||
                hasDefectPhenolic != null ||
                hasDefectPotato != null ||
                isScoreCalculated != null;
    }
    
    public Boolean isHasDefectMoldy() {
        return hasDefectMoldy;
    }

    public void setHasDefectMoldy(Boolean hasDefectMoldy) {
        this.hasDefectMoldy = hasDefectMoldy;
    }

    public Boolean isHasDefectPhenolic() {
        return hasDefectPhenolic;
    }

    public void setHasDefectPhenolic(Boolean hasDefectPhenolic) {
        this.hasDefectPhenolic = hasDefectPhenolic;
    }

    public Boolean isHasDefectPotato() {
        return hasDefectPotato;
    }

    public void setHasDefectPotato(Boolean hasDefectPotato) {
        this.hasDefectPotato = hasDefectPotato;
    }
    
    public int getNonUniformCups() {
        return nonUniformCups;
    }

    public void setNonUniformCups(int nonUniformCups) {
        this.nonUniformCups = nonUniformCups;
    }

    public int getDeffectiveCups() {
        return deffectiveCups;
    }

    public void setDeffectiveCups(int deffectiveCups) {
        this.deffectiveCups = deffectiveCups;
    }

    public BigDecimal getScore() {
        return score;
    }

    public void setScore(BigDecimal score) {
        this.score = score;
    }

    public Boolean isIsScoreCalculated() {
        return isScoreCalculated;
    }

    public void setIsScoreCalculated(Boolean isScoreCalculated) {
        this.isScoreCalculated = isScoreCalculated;
    }

    public List<AffectiveValueDto> getValues() {
        return values;
    }

    public void setValues(List<AffectiveValueDto> values) {
        this.values = values;
    }



    
    
}
