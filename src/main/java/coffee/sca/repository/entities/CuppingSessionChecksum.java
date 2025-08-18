package coffee.sca.repository.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.ZonedDateTime;
import java.util.UUID;

/**
 *
 * @author Jaguilar
 */
@Entity
@Table(name = "cupping_session_checksum")
public class CuppingSessionChecksum {

    @Id
    @Column(name = "checksum")
    private Long checksum;
    @Column(name = "uid_user")
    private UUID uidUser;
    @Column(name = "last_datetime")
    private ZonedDateTime lastDatetime;
    @Column(name = "count")
    private Integer count;

    public CuppingSessionChecksum() {
    }

    public CuppingSessionChecksum(long checksum) {
        this.checksum = checksum;
    }

    public CuppingSessionChecksum(long checksum, UUID uidUser) {
        this.checksum = checksum;
        this.uidUser = uidUser;
    }
    

    public Long getChecksum() {
        return checksum;
    }

    public void setChecksum(Long checksum) {
        this.checksum = checksum;
    }

    public UUID getUidUser() {
        return uidUser;
    }

    public void setUidUser(UUID uidUser) {
        this.uidUser = uidUser;
    }

    public ZonedDateTime getLastDatetime() {
        return lastDatetime;
    }

    public void setLastDatetime(ZonedDateTime lastDatetime) {
        this.lastDatetime = lastDatetime;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }
    
}
