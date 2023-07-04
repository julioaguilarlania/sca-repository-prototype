/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package coffee.sca.repository.entities;

import java.io.Serializable;
import java.util.Collection;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

/**
 *
 * @author JulioAguilar
 */
@Entity
@Table(name = "coffee_variety")
@NamedQueries({
    @NamedQuery(name = "CoffeeVariety.findAll", query = "SELECT c FROM CoffeeVariety c")})
public class CoffeeVariety implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "variety_id")
    private Integer varietyId;
    @Basic(optional = false)
    @Column(name = "name")
    private String name;
    @Column(name = "species")
    private String species;
    @JoinTable(name = "farm_varieties", joinColumns = {
        @JoinColumn(name = "variety_id", referencedColumnName = "variety_id")}, inverseJoinColumns = {
        @JoinColumn(name = "farm_id", referencedColumnName = "farm_id")})
    @ManyToMany
    private Collection<Farm> farmCollection;
    @ManyToMany(mappedBy = "coffeeVarietyCollection")
    private Collection<CoffeeSample> coffeeSampleCollection;

    public CoffeeVariety() {
    }

    public CoffeeVariety(Integer varietyId) {
        this.varietyId = varietyId;
    }

    public CoffeeVariety(Integer varietyId, String name) {
        this.varietyId = varietyId;
        this.name = name;
    }

    public Integer getVarietyId() {
        return varietyId;
    }

    public void setVarietyId(Integer varietyId) {
        this.varietyId = varietyId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public Collection<Farm> getFarmCollection() {
        return farmCollection;
    }

    public void setFarmCollection(Collection<Farm> farmCollection) {
        this.farmCollection = farmCollection;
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
        hash += (varietyId != null ? varietyId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CoffeeVariety)) {
            return false;
        }
        CoffeeVariety other = (CoffeeVariety) object;
        if ((this.varietyId == null && other.varietyId != null) || (this.varietyId != null && !this.varietyId.equals(other.varietyId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "coffee.sca.repository.entities.CoffeeVariety[ varietyId=" + varietyId + " ]";
    }
    
}
