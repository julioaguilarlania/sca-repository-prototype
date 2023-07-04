/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package coffee.sca.repository.entities;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

/**
 *
 * @author JulioAguilar
 */
@Entity
@Table(name = "coffee_sample")
@NamedQueries({
    @NamedQuery(name = "CoffeeSample.findAll", query = "SELECT c FROM CoffeeSample c")})
public class CoffeeSample implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Lob
    @Column(name = "uid_sample")
    private Object uidSample;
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
    @Lob
    @Column(name = "extended_information")
    private Object extendedInformation;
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "uidSample")
    private Collection<AssessmentExtrinsic> assessmentExtrinsicCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "uidSample")
    private Collection<AssessmentDescriptive> assessmentDescriptiveCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "uidSample")
    private Collection<AssessmentAffective> assessmentAffectiveCollection;
    @JoinColumn(name = "uid_lot", referencedColumnName = "uid_lot")
    @ManyToOne
    private CoffeeLot uidLot;
    @JoinColumn(name = "uid_session", referencedColumnName = "uid_session")
    @ManyToOne(optional = false)
    private CuppingSession uidSession;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "uidSample")
    private Collection<CoffeeProcessing> coffeeProcessingCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "uidSample")
    private Collection<AssessmentPhysical> assessmentPhysicalCollection;

    public CoffeeSample() {
    }

    public CoffeeSample(Object uidSample) {
        this.uidSample = uidSample;
    }

    public CoffeeSample(Object uidSample, Date sampleDate) {
        this.uidSample = uidSample;
        this.sampleDate = sampleDate;
    }

    public Object getUidSample() {
        return uidSample;
    }

    public void setUidSample(Object uidSample) {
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

    public Object getExtendedInformation() {
        return extendedInformation;
    }

    public void setExtendedInformation(Object extendedInformation) {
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

    public Collection<AssessmentExtrinsic> getAssessmentExtrinsicCollection() {
        return assessmentExtrinsicCollection;
    }

    public void setAssessmentExtrinsicCollection(Collection<AssessmentExtrinsic> assessmentExtrinsicCollection) {
        this.assessmentExtrinsicCollection = assessmentExtrinsicCollection;
    }

    public Collection<AssessmentDescriptive> getAssessmentDescriptiveCollection() {
        return assessmentDescriptiveCollection;
    }

    public void setAssessmentDescriptiveCollection(Collection<AssessmentDescriptive> assessmentDescriptiveCollection) {
        this.assessmentDescriptiveCollection = assessmentDescriptiveCollection;
    }

    public Collection<AssessmentAffective> getAssessmentAffectiveCollection() {
        return assessmentAffectiveCollection;
    }

    public void setAssessmentAffectiveCollection(Collection<AssessmentAffective> assessmentAffectiveCollection) {
        this.assessmentAffectiveCollection = assessmentAffectiveCollection;
    }

    public CoffeeLot getUidLot() {
        return uidLot;
    }

    public void setUidLot(CoffeeLot uidLot) {
        this.uidLot = uidLot;
    }

    public CuppingSession getUidSession() {
        return uidSession;
    }

    public void setUidSession(CuppingSession uidSession) {
        this.uidSession = uidSession;
    }

    public Collection<CoffeeProcessing> getCoffeeProcessingCollection() {
        return coffeeProcessingCollection;
    }

    public void setCoffeeProcessingCollection(Collection<CoffeeProcessing> coffeeProcessingCollection) {
        this.coffeeProcessingCollection = coffeeProcessingCollection;
    }

    public Collection<AssessmentPhysical> getAssessmentPhysicalCollection() {
        return assessmentPhysicalCollection;
    }

    public void setAssessmentPhysicalCollection(Collection<AssessmentPhysical> assessmentPhysicalCollection) {
        this.assessmentPhysicalCollection = assessmentPhysicalCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (uidSample != null ? uidSample.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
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
        return "coffee.sca.repository.entities.CoffeeSample[ uidSample=" + uidSample + " ]";
    }
    
}
