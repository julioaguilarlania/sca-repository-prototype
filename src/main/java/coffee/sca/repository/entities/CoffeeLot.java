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
import jakarta.persistence.Lob;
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
@Table(name = "coffee_lot")
@NamedQueries({
    @NamedQuery(name = "CoffeeLot.findAll", query = "SELECT c FROM CoffeeLot c")})
public class CoffeeLot implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Lob
    @Column(name = "uid_lot")
    private Object uidLot;
    @Column(name = "lot_description")
    private String lotDescription;
    @Column(name = "lot_weight")
    private String lotWeight;
    @Column(name = "export_date")
    @Temporal(TemporalType.DATE)
    private Date exportDate;
    @Column(name = "ico_number")
    private String icoNumber;
    @Column(name = "slic_number")
    private String slicNumber;
    @Column(name = "number_bags")
    private String numberBags;
    @Column(name = "bag_weight")
    private String bagWeight;
    @Column(name = "packaging_material")
    private String packagingMaterial;
    @Lob
    @Column(name = "extended_information")
    private Object extendedInformation;
    @OneToMany(mappedBy = "uidLot")
    private Collection<CoffeeSample> coffeeSampleCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "uidLot")
    private Collection<Grading> gradingCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "uidLot")
    private Collection<Certification> certificationCollection;

    public CoffeeLot() {
    }

    public CoffeeLot(Object uidLot) {
        this.uidLot = uidLot;
    }

    public Object getUidLot() {
        return uidLot;
    }

    public void setUidLot(Object uidLot) {
        this.uidLot = uidLot;
    }

    public String getLotDescription() {
        return lotDescription;
    }

    public void setLotDescription(String lotDescription) {
        this.lotDescription = lotDescription;
    }

    public String getLotWeight() {
        return lotWeight;
    }

    public void setLotWeight(String lotWeight) {
        this.lotWeight = lotWeight;
    }

    public Date getExportDate() {
        return exportDate;
    }

    public void setExportDate(Date exportDate) {
        this.exportDate = exportDate;
    }

    public String getIcoNumber() {
        return icoNumber;
    }

    public void setIcoNumber(String icoNumber) {
        this.icoNumber = icoNumber;
    }

    public String getSlicNumber() {
        return slicNumber;
    }

    public void setSlicNumber(String slicNumber) {
        this.slicNumber = slicNumber;
    }

    public String getNumberBags() {
        return numberBags;
    }

    public void setNumberBags(String numberBags) {
        this.numberBags = numberBags;
    }

    public String getBagWeight() {
        return bagWeight;
    }

    public void setBagWeight(String bagWeight) {
        this.bagWeight = bagWeight;
    }

    public String getPackagingMaterial() {
        return packagingMaterial;
    }

    public void setPackagingMaterial(String packagingMaterial) {
        this.packagingMaterial = packagingMaterial;
    }

    public Object getExtendedInformation() {
        return extendedInformation;
    }

    public void setExtendedInformation(Object extendedInformation) {
        this.extendedInformation = extendedInformation;
    }

    public Collection<CoffeeSample> getCoffeeSampleCollection() {
        return coffeeSampleCollection;
    }

    public void setCoffeeSampleCollection(Collection<CoffeeSample> coffeeSampleCollection) {
        this.coffeeSampleCollection = coffeeSampleCollection;
    }

    public Collection<Grading> getGradingCollection() {
        return gradingCollection;
    }

    public void setGradingCollection(Collection<Grading> gradingCollection) {
        this.gradingCollection = gradingCollection;
    }

    public Collection<Certification> getCertificationCollection() {
        return certificationCollection;
    }

    public void setCertificationCollection(Collection<Certification> certificationCollection) {
        this.certificationCollection = certificationCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (uidLot != null ? uidLot.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CoffeeLot)) {
            return false;
        }
        CoffeeLot other = (CoffeeLot) object;
        if ((this.uidLot == null && other.uidLot != null) || (this.uidLot != null && !this.uidLot.equals(other.uidLot))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "coffee.sca.repository.entities.CoffeeLot[ uidLot=" + uidLot + " ]";
    }
    
}
