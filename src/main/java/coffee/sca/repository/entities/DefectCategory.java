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
@Table(name = "defect_category")
@NamedQueries({
    @NamedQuery(name = "DefectCategory.findAll", query = "SELECT d FROM DefectCategory d")})
public class DefectCategory implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "defect_id")
    private Integer defectId;
    @Basic(optional = false)
    @Column(name = "category")
    private String category;
    @Basic(optional = false)
    @Column(name = "name")
    private String name;
    @Basic(optional = false)
    @Column(name = "full_defect_equivalent")
    private int fullDefectEquivalent;

    public DefectCategory() {
    }

    public DefectCategory(Integer defectId) {
        this.defectId = defectId;
    }

    public DefectCategory(Integer defectId, String category, String name, int fullDefectEquivalent) {
        this.defectId = defectId;
        this.category = category;
        this.name = name;
        this.fullDefectEquivalent = fullDefectEquivalent;
    }

    public Integer getDefectId() {
        return defectId;
    }

    public void setDefectId(Integer defectId) {
        this.defectId = defectId;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getFullDefectEquivalent() {
        return fullDefectEquivalent;
    }

    public void setFullDefectEquivalent(int fullDefectEquivalent) {
        this.fullDefectEquivalent = fullDefectEquivalent;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (defectId != null ? defectId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof DefectCategory)) {
            return false;
        }
        DefectCategory other = (DefectCategory) object;
        if ((this.defectId == null && other.defectId != null) || (this.defectId != null && !this.defectId.equals(other.defectId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "coffee.sca.repository.entities.DefectCategory[ defectId=" + defectId + " ]";
    }
    
}
