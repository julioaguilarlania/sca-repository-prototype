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
@Table(name="processing_information")
public class ProcessingInformation {

    @Id
    @Column(name="uid_sample")
    private UUID sampleId;
    @Basic
    @Column(name="wet_mill_name_available")
    private Boolean wetMillNameAvailable;
    @Basic
    @Column(name="wet_mill_name")
    private String wetMillName;
    @Basic
    @Column(name="dry_mill_name_available")
    private Boolean dryMillNameAvailable;
    @Basic
    @Column(name="dry_mill_name")
    private String dryMillName;
    @Basic
    @Column(name="other_processors_information_available")
    private Boolean otherProcessorsInfoAvailable;
    @Basic
    @Column(name="other_processors_information")
    private String otherProcessorsInfo;
    @Basic
    @Column(name="wash_processed")
    private Boolean washProcessed;
    @Basic
    @Column(name="wash_process_description")
    private String washProcessDescription;
    @Basic
    @Column(name="natural_processed")
    private Boolean naturalProcessed;
    @Basic
    @Column(name="natural_process_description")
    private String naturalProcessDescription;
    @Basic
    @Column(name="other_process_information_available")
    private Boolean otherProcessInfoAvailable;
    @Basic
    @Column(name="other_process_information")
    private String otherProcessInfo;

    public UUID getSampleId() {
        return sampleId;
    }

    public void setSampleId(UUID sampleId) {
        this.sampleId = sampleId;
    }

    public Boolean isWetMillNameAvailable() {
        return wetMillNameAvailable;
    }

    public void setWetMillNameAvailable(Boolean wetMillNameAvailable) {
        this.wetMillNameAvailable = wetMillNameAvailable;
    }
    
    public String getWetMillName() {
        return wetMillName;
    }

    public void setWetMillName(String wetMillName) {
        this.wetMillName = wetMillName;
    }

    public Boolean isDryMillNameAvailable() {
        return dryMillNameAvailable;
    }

    public void setDryMillNameAvailable(Boolean dryMillNameAvailable) {
        this.dryMillNameAvailable = dryMillNameAvailable;
    }

    public String getDryMillName() {
        return dryMillName;
    }

    public void setDryMillName(String dryMillName) {
        this.dryMillName = dryMillName;
    }

    public Boolean isOtherProcessorsInfoAvailable() {
        return otherProcessorsInfoAvailable;
    }

    public void setOtherProcessorsInfoAvailable(Boolean otherProcessorsInfoAvailable) {
        this.otherProcessorsInfoAvailable = otherProcessorsInfoAvailable;
    }

    public String getOtherProcessorsInfo() {
        return otherProcessorsInfo;
    }

    public void setOtherProcessorsInfo(String otherProcessorsInfo) {
        this.otherProcessorsInfo = otherProcessorsInfo;
    }

    public Boolean isWashProcessed() {
        return washProcessed;
    }

    public void setWashProcessed(Boolean washProcessed) {
        this.washProcessed = washProcessed;
    }

    public String getWashProcessDescription() {
        return washProcessDescription;
    }

    public void setWashProcessDescription(String washProcessDescription) {
        this.washProcessDescription = washProcessDescription;
    }

    public Boolean isNaturalProcessed() {
        return naturalProcessed;
    }

    public void setNaturalProcessed(Boolean naturalProcessed) {
        this.naturalProcessed = naturalProcessed;
    }

    public String getNaturalProcessDescription() {
        return naturalProcessDescription;
    }

    public void setNaturalProcessDescription(String naturalProcessDescription) {
        this.naturalProcessDescription = naturalProcessDescription;
    }

    public Boolean isOtherProcessInfoAvailable() {
        return otherProcessInfoAvailable;
    }

    public void setOtherProcessInfoAvailable(Boolean otherProcessInfoAvailable) {
        this.otherProcessInfoAvailable = otherProcessInfoAvailable;
    }

    public String getOtherProcessInfo() {
        return otherProcessInfo;
    }

    public void setOtherProcessInfo(String otherProcessInfo) {
        this.otherProcessInfo = otherProcessInfo;
    }
    
    
}
