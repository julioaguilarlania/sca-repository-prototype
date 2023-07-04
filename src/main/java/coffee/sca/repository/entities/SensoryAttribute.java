/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package coffee.sca.repository.entities;

import java.io.Serializable;
import java.util.Collection;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

/**
 *
 * @author JulioAguilar
 */
@Entity
@Table(name = "sensory_attribute")
@NamedQueries({
    @NamedQuery(name = "SensoryAttribute.findAll", query = "SELECT s FROM SensoryAttribute s")})
public class SensoryAttribute implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "name")
    private String name;
    @Basic(optional = false)
    @Column(name = "display_order")
    private int displayOrder;
    @Basic(optional = false)
    @Column(name = "is_affective")
    private boolean isAffective;
    @Basic(optional = false)
    @Column(name = "is_descriptive")
    private boolean isDescriptive;
    @Basic(optional = false)
    @Column(name = "sections")
    private String sections;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "sensoryName")
    private Collection<CataDescriptor> cataDescriptorCollection;

    public SensoryAttribute() {
    }

    public SensoryAttribute(String name) {
        this.name = name;
    }

    public SensoryAttribute(String name, int displayOrder, boolean isAffective, boolean isDescriptive, String sections) {
        this.name = name;
        this.displayOrder = displayOrder;
        this.isAffective = isAffective;
        this.isDescriptive = isDescriptive;
        this.sections = sections;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDisplayOrder() {
        return displayOrder;
    }

    public void setDisplayOrder(int displayOrder) {
        this.displayOrder = displayOrder;
    }

    public boolean getIsAffective() {
        return isAffective;
    }

    public void setIsAffective(boolean isAffective) {
        this.isAffective = isAffective;
    }

    public boolean getIsDescriptive() {
        return isDescriptive;
    }

    public void setIsDescriptive(boolean isDescriptive) {
        this.isDescriptive = isDescriptive;
    }

    public String getSections() {
        return sections;
    }

    public void setSections(String sections) {
        this.sections = sections;
    }

    public Collection<CataDescriptor> getCataDescriptorCollection() {
        return cataDescriptorCollection;
    }

    public void setCataDescriptorCollection(Collection<CataDescriptor> cataDescriptorCollection) {
        this.cataDescriptorCollection = cataDescriptorCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (name != null ? name.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof SensoryAttribute)) {
            return false;
        }
        SensoryAttribute other = (SensoryAttribute) object;
        if ((this.name == null && other.name != null) || (this.name != null && !this.name.equals(other.name))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "coffee.sca.repository.entities.SensoryAttribute[ name=" + name + " ]";
    }
    
}
