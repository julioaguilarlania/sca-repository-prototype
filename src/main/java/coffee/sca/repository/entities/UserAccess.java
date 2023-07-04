/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package coffee.sca.repository.entities;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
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
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.util.UUID;

/**
 *
 * @author JulioAguilar
 */
@Entity
@Table(name = "user_access")
@NamedQueries({
    @NamedQuery(name = "UserAccess.findAll", query = "SELECT u FROM UserAccess u")})
public class UserAccess implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue
    @Column(name = "uid_user")
    private UUID uidUser;
    @Basic(optional = false)
    @Column(name = "name")
    private String name;
    @Column(name = "email")
    private String email;
    @Column(name = "status")
    private String status;
    @Column(name = "access_key")
    private String accessKey;
    @Column(name = "access_token")
    private String accessToken;
    @Column(name = "access_token_expiration")
    @Temporal(TemporalType.DATE)
    private Date accessTokenExpiration;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "uidUser")
    private Collection<RequestLog> requestLogCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "uidUser")
    private Collection<OperationLog> operationLogCollection;
    @JoinColumn(name = "role_name", referencedColumnName = "name")
    @ManyToOne(optional = false)
    private Role roleName;

    public UserAccess() {
    }

    public UserAccess(UUID uidUser) {
        this.uidUser = uidUser;
    }

    public UserAccess(UUID uidUser, String name) {
        this.uidUser = uidUser;
        this.name = name;
    }

    public UUID getUidUser() {
        return uidUser;
    }

    public void setUidUser(UUID uidUser) {
        this.uidUser = uidUser;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAccessKey() {
        return accessKey;
    }

    public void setAccessKey(String accessKey) {
        this.accessKey = accessKey;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public Date getAccessTokenExpiration() {
        return accessTokenExpiration;
    }

    public void setAccessTokenExpiration(Date accessTokenExpiration) {
        this.accessTokenExpiration = accessTokenExpiration;
    }

    public Collection<RequestLog> getRequestLogCollection() {
        return requestLogCollection;
    }

    public void setRequestLogCollection(Collection<RequestLog> requestLogCollection) {
        this.requestLogCollection = requestLogCollection;
    }

    public Collection<OperationLog> getOperationLogCollection() {
        return operationLogCollection;
    }

    public void setOperationLogCollection(Collection<OperationLog> operationLogCollection) {
        this.operationLogCollection = operationLogCollection;
    }

    public Role getRoleName() {
        return roleName;
    }

    public void setRoleName(Role roleName) {
        this.roleName = roleName;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (uidUser != null ? uidUser.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof UserAccess)) {
            return false;
        }
        UserAccess other = (UserAccess) object;
        if ((this.uidUser == null && other.uidUser != null) || (this.uidUser != null && !this.uidUser.equals(other.uidUser))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "coffee.sca.repository.entities.UserAccess[ uidUser=" + uidUser + " ]";
    }
    
}
