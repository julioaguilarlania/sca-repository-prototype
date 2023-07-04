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
@Table(name = "coffee_processing")
@NamedQueries({
    @NamedQuery(name = "CoffeeProcessing.findAll", query = "SELECT c FROM CoffeeProcessing c")})
public class CoffeeProcessing implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "processor_id")
    private Integer processorId;
    @Column(name = "process_type")
    private String processType;
    @Column(name = "processor_name")
    private String processorName;
    @Column(name = "description")
    private String description;
    @Column(name = "mill_name")
    private String millName;
    @JoinColumn(name = "uid_sample", referencedColumnName = "uid_sample")
    @ManyToOne(optional = false)
    private CoffeeSample uidSample;

    public CoffeeProcessing() {
    }

    public CoffeeProcessing(Integer processorId) {
        this.processorId = processorId;
    }

    public Integer getProcessorId() {
        return processorId;
    }

    public void setProcessorId(Integer processorId) {
        this.processorId = processorId;
    }

    public String getProcessType() {
        return processType;
    }

    public void setProcessType(String processType) {
        this.processType = processType;
    }

    public String getProcessorName() {
        return processorName;
    }

    public void setProcessorName(String processorName) {
        this.processorName = processorName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMillName() {
        return millName;
    }

    public void setMillName(String millName) {
        this.millName = millName;
    }

    public CoffeeSample getUidSample() {
        return uidSample;
    }

    public void setUidSample(CoffeeSample uidSample) {
        this.uidSample = uidSample;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (processorId != null ? processorId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CoffeeProcessing)) {
            return false;
        }
        CoffeeProcessing other = (CoffeeProcessing) object;
        if ((this.processorId == null && other.processorId != null) || (this.processorId != null && !this.processorId.equals(other.processorId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "coffee.sca.repository.entities.CoffeeProcessing[ processorId=" + processorId + " ]";
    }
    
}
