/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package coffee.sca.repository.entities;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

/**
 *
 * @author JulioAguilar
 */
@Entity
@Table(name = "farm")
@NamedQueries({
    @NamedQuery(name = "Farm.findAll", query = "SELECT f FROM Farm f")})
public class Farm implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "farm_id")
    private Integer farmId;
    @Basic(optional = false)
    @Column(name = "farm_name")
    private String farmName;
    @Column(name = "location_region")
    private String locationRegion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "gps_latitude")
    private BigDecimal gpsLatitude;
    @Column(name = "gps_longitude")
    private BigDecimal gpsLongitude;
    @Column(name = "gps_elevation")
    private BigDecimal gpsElevation;
    @Column(name = "branding")
    private String branding;
    @Column(name = "soil_type")
    private String soilType;
    @Column(name = "agricultural_style")
    private String agriculturalStyle;
    @Lob
    @Column(name = "extended_information")
    private Object extendedInformation;
    @ManyToMany(mappedBy = "farmCollection")
    private Collection<CoffeeVariety> coffeeVarietyCollection;
    @ManyToMany(mappedBy = "farmCollection")
    private Collection<CoffeeSample> coffeeSampleCollection;

    public Farm() {
    }

    public Farm(Integer farmId) {
        this.farmId = farmId;
    }

    public Farm(Integer farmId, String farmName) {
        this.farmId = farmId;
        this.farmName = farmName;
    }

    public Integer getFarmId() {
        return farmId;
    }

    public void setFarmId(Integer farmId) {
        this.farmId = farmId;
    }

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

    public BigDecimal getGpsElevation() {
        return gpsElevation;
    }

    public void setGpsElevation(BigDecimal gpsElevation) {
        this.gpsElevation = gpsElevation;
    }

    public String getBranding() {
        return branding;
    }

    public void setBranding(String branding) {
        this.branding = branding;
    }

    public String getSoilType() {
        return soilType;
    }

    public void setSoilType(String soilType) {
        this.soilType = soilType;
    }

    public String getAgriculturalStyle() {
        return agriculturalStyle;
    }

    public void setAgriculturalStyle(String agriculturalStyle) {
        this.agriculturalStyle = agriculturalStyle;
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

    public Collection<CoffeeSample> getCoffeeSampleCollection() {
        return coffeeSampleCollection;
    }

    public void setCoffeeSampleCollection(Collection<CoffeeSample> coffeeSampleCollection) {
        this.coffeeSampleCollection = coffeeSampleCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (farmId != null ? farmId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Farm)) {
            return false;
        }
        Farm other = (Farm) object;
        if ((this.farmId == null && other.farmId != null) || (this.farmId != null && !this.farmId.equals(other.farmId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "coffee.sca.repository.entities.Farm[ farmId=" + farmId + " ]";
    }
    
}
