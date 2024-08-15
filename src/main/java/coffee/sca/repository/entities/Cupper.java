/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package coffee.sca.repository.entities;

import jakarta.persistence.Basic;
import java.io.Serializable;
import java.util.Collection;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import java.util.UUID;

/**
 *
 * @author JulioAguilar
 */
@Entity
@Table(name = "cupper")
public class Cupper implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue
    @Column(name = "uid_cupper")
    private UUID uidCupper;
    /*
    @Column(name = "email")
    private String email;
    @Column(name = "name")
    private String name;
    */

    public Cupper() {
    }

    public Cupper(UUID uidCupper) {
        this.uidCupper = uidCupper;
    }

    public UUID getUidCupper() {
        return uidCupper;
    }

    public void setUidCupper(UUID uidCupper) {
        this.uidCupper = uidCupper;
    }

    /*
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    */


    @Basic(optional = false)
    @Column(name="id")
    private String id;
    @Basic(optional = true)
    @Column(name = "country")
    private String country;
    @Basic(optional = true)
    @Column(name = "role")
    private String role;
    @Basic(optional = true)
    @Column(name = "other_information")
    private String otherInformation;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getOtherInformation() {
        return otherInformation;
    }

    public void setOtherInformation(String otherInformation) {
        this.otherInformation = otherInformation;
    }
    
    

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (uidCupper != null ? uidCupper.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Cupper)) {
            return false;
        }
        Cupper other = (Cupper) object;
        if ((this.uidCupper == null && other.uidCupper != null) || (this.uidCupper != null && !this.uidCupper.equals(other.uidCupper))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Cupper[ uidCupper=" + uidCupper + " ]";
    }
    
}
