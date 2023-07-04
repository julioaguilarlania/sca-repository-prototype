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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

/**
 *
 * @author JulioAguilar
 */
@Entity
@Table(name = "grading")
@NamedQueries({
    @NamedQuery(name = "Grading.findAll", query = "SELECT g FROM Grading g")})
public class Grading implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "grading_id")
    private Integer gradingId;
    @Column(name = "size")
    private String size;
    @Column(name = "origin_quality_grade")
    private String originQualityGrade;
    @Column(name = "bean_shape")
    private String beanShape;
    @JoinColumn(name = "uid_lot", referencedColumnName = "uid_lot")
    @ManyToOne(optional = false)
    private CoffeeLot uidLot;

    public Grading() {
    }

    public Grading(Integer gradingId) {
        this.gradingId = gradingId;
    }

    public Integer getGradingId() {
        return gradingId;
    }

    public void setGradingId(Integer gradingId) {
        this.gradingId = gradingId;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getOriginQualityGrade() {
        return originQualityGrade;
    }

    public void setOriginQualityGrade(String originQualityGrade) {
        this.originQualityGrade = originQualityGrade;
    }

    public String getBeanShape() {
        return beanShape;
    }

    public void setBeanShape(String beanShape) {
        this.beanShape = beanShape;
    }

    public CoffeeLot getUidLot() {
        return uidLot;
    }

    public void setUidLot(CoffeeLot uidLot) {
        this.uidLot = uidLot;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (gradingId != null ? gradingId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Grading)) {
            return false;
        }
        Grading other = (Grading) object;
        if ((this.gradingId == null && other.gradingId != null) || (this.gradingId != null && !this.gradingId.equals(other.gradingId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "coffee.sca.repository.entities.Grading[ gradingId=" + gradingId + " ]";
    }
    
}
