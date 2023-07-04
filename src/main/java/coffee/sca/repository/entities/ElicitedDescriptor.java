/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package coffee.sca.repository.entities;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

/**
 *
 * @author JulioAguilar
 */
@Entity
@Table(name = "elicited_descriptor")
@NamedQueries({
    @NamedQuery(name = "ElicitedDescriptor.findAll", query = "SELECT e FROM ElicitedDescriptor e")})
public class ElicitedDescriptor implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "elicited_id")
    private Integer elicitedId;
    @Basic(optional = false)
    @Column(name = "descriptor")
    private String descriptor;

    public ElicitedDescriptor() {
    }

    public ElicitedDescriptor(Integer elicitedId) {
        this.elicitedId = elicitedId;
    }

    public ElicitedDescriptor(Integer elicitedId, String descriptor) {
        this.elicitedId = elicitedId;
        this.descriptor = descriptor;
    }

    public Integer getElicitedId() {
        return elicitedId;
    }

    public void setElicitedId(Integer elicitedId) {
        this.elicitedId = elicitedId;
    }

    public String getDescriptor() {
        return descriptor;
    }

    public void setDescriptor(String descriptor) {
        this.descriptor = descriptor;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (elicitedId != null ? elicitedId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ElicitedDescriptor)) {
            return false;
        }
        ElicitedDescriptor other = (ElicitedDescriptor) object;
        if ((this.elicitedId == null && other.elicitedId != null) || (this.elicitedId != null && !this.elicitedId.equals(other.elicitedId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "coffee.sca.repository.entities.ElicitedDescriptor[ elicitedId=" + elicitedId + " ]";
    }
    
}
