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
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.UUID;

/**
 *
 * @author JulioAguilar
 */
@Entity
@Table(name = "cupper")
@NamedQueries({
    @NamedQuery(name = "Cupper.findAll", query = "SELECT c FROM Cupper c")})
public class Cupper implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue
    @Column(name = "uid_cupper")
    private UUID uidCupper;
    @Column(name = "email")
    private String email;
    @Column(name = "name")
    private String name;
    @JoinColumn(name = "company_id", referencedColumnName = "company_id")
    @ManyToOne
    private Company companyId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "uidCupper")
    private Collection<AssessmentExtrinsic> assessmentExtrinsicCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "uidCupper")
    private Collection<AssessmentDescriptive> assessmentDescriptiveCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "uidCupper")
    private Collection<AssessmentAffective> assessmentAffectiveCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "uidCupper")
    private Collection<AssessmentPhysical> assessmentPhysicalCollection;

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

    public Collection<AssessmentExtrinsic> getAssessmentExtrinsicCollection() {
        return assessmentExtrinsicCollection;
    }

    public void setAssessmentExtrinsicCollection(Collection<AssessmentExtrinsic> assessmentExtrinsicCollection) {
        this.assessmentExtrinsicCollection = assessmentExtrinsicCollection;
    }

    public Company getCompanyId() {
        return companyId;
    }

    public void setCompanyId(Company companyId) {
        this.companyId = companyId;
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

    public Collection<AssessmentPhysical> getAssessmentPhysicalCollection() {
        return assessmentPhysicalCollection;
    }

    public void setAssessmentPhysicalCollection(Collection<AssessmentPhysical> assessmentPhysicalCollection) {
        this.assessmentPhysicalCollection = assessmentPhysicalCollection;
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
        return "coffee.sca.repository.entities.Cupper[ uidCupper=" + uidCupper + " ]";
    }
    
}
