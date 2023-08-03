package coffee.sca.repository.dtos;

/**
 *
 * @author jaguilar
 */
public class AffectiveValueDto {
    String sensoryName;
    Integer impressionOfQuality;
    String comments;

    public String getSensoryName() {
        return sensoryName;
    }

    public void setSensoryName(String sensoryName) {
        this.sensoryName = sensoryName;
    }

    public Integer getImpressionOfQuality() {
        return impressionOfQuality;
    }

    public void setImpressionOfQuality(Integer impressionOfQuality) {
        this.impressionOfQuality = impressionOfQuality;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }
    
    @Override
    public String toString() {
        return "AffectiveValueDto {" + sensoryName + ", " + impressionOfQuality + '}';
    }
}
