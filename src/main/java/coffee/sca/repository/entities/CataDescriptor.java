package coffee.sca.repository.entities;

import java.io.Serializable;
import java.util.Collection;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

/**
 *
 * @author JulioAguilar
 */
@Entity
@Table(name = "cata_descriptor")
public class CataDescriptor implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "cata_id")
    private Integer cataId;
    @Basic(optional = false)
    @Column(name = "category")
    private String category;
    @Basic(optional = false)
    @Column(name = "descriptor")
    private String descriptor;
    @Basic(optional = false)
    @Column(name = "display_order")
    private int displayOrder;
    @Column(name = "description")
    private String description;
    @Column(name = "api_version")
    private Integer apiVersion;
    @OneToMany(mappedBy = "variantOf")
    private Collection<CataDescriptor> cataDescriptorCollection;
    @JoinColumn(name = "variant_of", referencedColumnName = "cata_id")
    @ManyToOne
    private CataDescriptor variantOf;
    @JoinColumn(name = "sensory_name", referencedColumnName = "name")
    @ManyToOne(optional = false)
    private SensoryAttribute sensoryName;

    public CataDescriptor() {
    }

    public CataDescriptor(Integer cataId) {
        this.cataId = cataId;
    }

    public CataDescriptor(Integer cataId, String category, String descriptor, int displayOrder) {
        this.cataId = cataId;
        this.category = category;
        this.descriptor = descriptor;
        this.displayOrder = displayOrder;
    }

    public Integer getCataId() {
        return cataId;
    }

    public void setCataId(Integer cataId) {
        this.cataId = cataId;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescriptor() {
        return descriptor;
    }

    public void setDescriptor(String descriptor) {
        this.descriptor = descriptor;
    }

    public int getDisplayOrder() {
        return displayOrder;
    }

    public void setDisplayOrder(int displayOrder) {
        this.displayOrder = displayOrder;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getApiVersion() {
        return apiVersion;
    }

    public void setApiVersion(Integer apiVersion) {
        this.apiVersion = apiVersion;
    }
    
    public Collection<CataDescriptor> getCataDescriptorCollection() {
        return cataDescriptorCollection;
    }

    public void setCataDescriptorCollection(Collection<CataDescriptor> cataDescriptorCollection) {
        this.cataDescriptorCollection = cataDescriptorCollection;
    }

    public CataDescriptor getVariantOf() {
        return variantOf;
    }

    public void setVariantOf(CataDescriptor variantOf) {
        this.variantOf = variantOf;
    }

    public SensoryAttribute getSensoryName() {
        return sensoryName;
    }

    public void setSensoryName(SensoryAttribute sensoryName) {
        this.sensoryName = sensoryName;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (cataId != null ? cataId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CataDescriptor)) {
            return false;
        }
        CataDescriptor other = (CataDescriptor) object;
        if ((this.cataId == null && other.cataId != null) || (this.cataId != null && !this.cataId.equals(other.cataId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "coffee.sca.repository.entities.CataDescriptor[ cataId=" + cataId + " ]";
    }
    
}
