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
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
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
@Table(name = "source_data_provider")
@NamedQueries({
    @NamedQuery(name = "SourceDataProvider.findAll", query = "SELECT s FROM SourceDataProvider s")})
public class SourceDataProvider implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "dataprovider_id")
    private Integer dataproviderId;
    @Basic(optional = false)
    @Column(name = "name")
    private String name;
    @Column(name = "description")
    private String description;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "dataproviderId")
    private Collection<CuppingSession> cuppingSessionCollection;

    public SourceDataProvider() {
    }

    public SourceDataProvider(Integer dataproviderId) {
        this.dataproviderId = dataproviderId;
    }

    public SourceDataProvider(Integer dataproviderId, String name) {
        this.dataproviderId = dataproviderId;
        this.name = name;
    }

    public Integer getDataproviderId() {
        return dataproviderId;
    }

    public void setDataproviderId(Integer dataproviderId) {
        this.dataproviderId = dataproviderId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Collection<CuppingSession> getCuppingSessionCollection() {
        return cuppingSessionCollection;
    }

    public void setCuppingSessionCollection(Collection<CuppingSession> cuppingSessionCollection) {
        this.cuppingSessionCollection = cuppingSessionCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (dataproviderId != null ? dataproviderId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof SourceDataProvider)) {
            return false;
        }
        SourceDataProvider other = (SourceDataProvider) object;
        if ((this.dataproviderId == null && other.dataproviderId != null) || (this.dataproviderId != null && !this.dataproviderId.equals(other.dataproviderId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "coffee.sca.repository.entities.SourceDataProvider[ dataproviderId=" + dataproviderId + " ]";
    }
    
}
