package coffee.sca.repository.entities;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;

/**
 *
 * @author Jaguilar
 */
@Entity
@Table(name="trading_information")
public class TradingInformation {
    
    @Id
    @Column(name="uid_sample")
    private UUID sampleId;
    @Basic
    @Column(name="size_grade_available")
    private Boolean sizeGradeAvailable;
    @Basic
    @Column(name="size_grade")
    private String sizeGrade;
    @Basic
    @Column(name="other_grade_available")
    private Boolean otherGradeAvailable;
    @Basic
    @Column(name="other_grade")
    private String otherGrade;
    @Basic
    @Column(name="ICO_mark_available")
    private Boolean ICOMarkAvailable;
    @Basic
    @Column(name="ICO_mark")
    private String ICOmark;
    @Basic
    @Column(name="other_information_available")
    private Boolean otherInfoAvailable;
    @Basic
    @Column(name="other_information")
    private String otherInfo;

    public UUID getSampleId() {
        return sampleId;
    }

    public void setSampleId(UUID sampleId) {
        this.sampleId = sampleId;
    }

    public String getSizeGrade() {
        return sizeGrade;
    }

    public void setSizeGrade(String sizeGrade) {
        this.sizeGrade = sizeGrade;
    }

    public String getOtherGrade() {
        return otherGrade;
    }

    public void setOtherGrade(String otherGrade) {
        this.otherGrade = otherGrade;
    }

    public String getICOmark() {
        return ICOmark;
    }

    public void setICOmark(String ICOmark) {
        this.ICOmark = ICOmark;
    }

    public String getOtherInfo() {
        return otherInfo;
    }

    public void setOtherInfo(String otherInfo) {
        this.otherInfo = otherInfo;
    }

    public Boolean getSizeGradeAvailable() {
        return sizeGradeAvailable;
    }

    public void setSizeGradeAvailable(Boolean sizeGradeAvailable) {
        this.sizeGradeAvailable = sizeGradeAvailable;
    }

    public Boolean getOtherGradeAvailable() {
        return otherGradeAvailable;
    }

    public void setOtherGradeAvailable(Boolean otherGradeAvailable) {
        this.otherGradeAvailable = otherGradeAvailable;
    }

    public Boolean getICOMarkAvailable() {
        return ICOMarkAvailable;
    }

    public void setICOMarkAvailable(Boolean ICOMarkAvailable) {
        this.ICOMarkAvailable = ICOMarkAvailable;
    }

    public Boolean getOtherInfoAvailable() {
        return otherInfoAvailable;
    }

    public void setOtherInfoAvailable(Boolean otherInfoAvailable) {
        this.otherInfoAvailable = otherInfoAvailable;
    }
    
    
    
    
}
