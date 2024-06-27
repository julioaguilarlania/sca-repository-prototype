package coffee.sca.repository.entities;

import com.fasterxml.jackson.databind.JsonNode;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.Transient;
import java.math.BigDecimal;
import java.util.UUID;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

/**
 *
 * @author JulioAguilar
 */
@Entity
@Table(name = "coffee_sample")
public class CoffeeSample implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Column(name = "uid_sample")
    @GeneratedValue
    private UUID uidSample;
    @Basic(optional = false)
    @Column(name = "sample_date")
    @Temporal(TemporalType.DATE)
    private Date sampleDate;
    @Column(name = "sample_number")
    private String sampleNumber;
    @Column(name = "sample_identifier")
    private String sampleIdentifier;
    @Column(name = "sample_weight")
    private String sampleWeight;
    @Column(name = "sample_type")
    private String sampleType;
    @Column(name = "sample_description")
    private String sampleDescription;
    @Column(name = "producer_name")
    private String producerName;
    @Column(name = "producer_info")
    private String producerInfo;
    @Column(name = "roast_level")
    private BigDecimal roastLevel;
    @Column(name = "extended_information")
    @JdbcTypeCode(SqlTypes.JSON)
    private JsonNode extendedInformation;
    @JoinTable(name = "sample_variety", joinColumns = {
        @JoinColumn(name = "uid_sample", referencedColumnName = "uid_sample")}, inverseJoinColumns = {
        @JoinColumn(name = "variety_id", referencedColumnName = "variety_id")})
    @ManyToMany
    private Collection<CoffeeVariety> coffeeVarietyCollection;
    @JoinTable(name = "farm_sample", joinColumns = {
        @JoinColumn(name = "uid_sample", referencedColumnName = "uid_sample")}, inverseJoinColumns = {
        @JoinColumn(name = "farm_id", referencedColumnName = "farm_id")})
    @ManyToMany
    private Collection<Farm> farmCollection;
    @JoinTable(name = "origin_sample", joinColumns = {
        @JoinColumn(name = "uid_sample", referencedColumnName = "uid_sample")}, inverseJoinColumns = {
        @JoinColumn(name = "origin_id", referencedColumnName = "origin_id")})
    @ManyToMany
    private Collection<Origin> originCollection;
    @JoinColumn(name = "uid_lot", referencedColumnName = "uid_lot")
    @ManyToOne
    private CoffeeLot uidLot;
    @JoinColumn(name = "uid_session", referencedColumnName = "uid_session")
    @ManyToOne(optional = false)
    private CuppingSession session;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "uidSample")
    private Collection<CoffeeProcessing> coffeeProcessingCollection;
    
    public CoffeeSample() {
    }

    public CoffeeSample(UUID uidSample) {
        this.uidSample = uidSample;
    }

    public CoffeeSample(UUID uidSample, Date sampleDate) {
        this.uidSample = uidSample;
        this.sampleDate = sampleDate;
    }

    public UUID getUidSample() {
        return uidSample;
    }

    public void setUidSample(UUID uidSample) {
        this.uidSample = uidSample;
    }

    public Date getSampleDate() {
        return sampleDate;
    }

    public void setSampleDate(Date sampleDate) {
        this.sampleDate = sampleDate;
    }

    public String getSampleNumber() {
        return sampleNumber;
    }

    public void setSampleNumber(String sampleNumber) {
        this.sampleNumber = sampleNumber;
    }

    public String getSampleIdentifier() {
        return sampleIdentifier;
    }

    public void setSampleIdentifier(String sampleIdentifier) {
        this.sampleIdentifier = sampleIdentifier;
    }

    public String getSampleWeight() {
        return sampleWeight;
    }

    public void setSampleWeight(String sampleWeight) {
        this.sampleWeight = sampleWeight;
    }

    public String getSampleType() {
        return sampleType;
    }

    public void setSampleType(String sampleType) {
        this.sampleType = sampleType;
    }

    public String getSampleDescription() {
        return sampleDescription;
    }

    public void setSampleDescription(String sampleDescription) {
        this.sampleDescription = sampleDescription;
    }

    public String getProducerName() {
        return producerName;
    }

    public void setProducerName(String producerName) {
        this.producerName = producerName;
    }

    public String getProducerInfo() {
        return producerInfo;
    }

    public void setProducerInfo(String producerInfo) {
        this.producerInfo = producerInfo;
    }

    public BigDecimal getRoastLevel() {
        return roastLevel;
    }

    public void setRoastLevel(BigDecimal roastLevel) {
        this.roastLevel = roastLevel;
    }

    
    public JsonNode getExtendedInformation() {
        return extendedInformation;
    }

    public void setExtendedInformation(JsonNode extendedInformation) {
        this.extendedInformation = extendedInformation;
    }

    public Collection<CoffeeVariety> getCoffeeVarietyCollection() {
        return coffeeVarietyCollection;
    }

    public void setCoffeeVarietyCollection(Collection<CoffeeVariety> coffeeVarietyCollection) {
        this.coffeeVarietyCollection = coffeeVarietyCollection;
    }

    public Collection<Farm> getFarmCollection() {
        return farmCollection;
    }

    public void setFarmCollection(Collection<Farm> farmCollection) {
        this.farmCollection = farmCollection;
    }

    public Collection<Origin> getOriginCollection() {
        return originCollection;
    }

    public void setOriginCollection(Collection<Origin> originCollection) {
        this.originCollection = originCollection;
    }

    public CoffeeLot getUidLot() {
        return uidLot;
    }

    public void setUidLot(CoffeeLot uidLot) {
        this.uidLot = uidLot;
    }

    public CuppingSession getSession() {
        return session;
    }

    public void setSession(CuppingSession session) {
        this.session = session;
    }

    public Collection<CoffeeProcessing> getCoffeeProcessingCollection() {
        return coffeeProcessingCollection;
    }

    public void setCoffeeProcessingCollection(Collection<CoffeeProcessing> coffeeProcessingCollection) {
        this.coffeeProcessingCollection = coffeeProcessingCollection;
    }

    @Transient
    private String id;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (uidSample != null ? uidSample.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof CoffeeSample)) {
            return false;
        }
        CoffeeSample other = (CoffeeSample) object;
        if ((this.uidSample == null && other.uidSample != null) || (this.uidSample != null && !this.uidSample.equals(other.uidSample))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CoffeeSample[ " + uidSample + " ]";
    }
    
}
