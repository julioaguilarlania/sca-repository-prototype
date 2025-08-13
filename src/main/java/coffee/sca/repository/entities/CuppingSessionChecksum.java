package coffee.sca.repository.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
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
    private long checksum;
    @Column(name = "uid_user")
    private UUID uidUser;

    public CuppingSessionChecksum() {
    }

    public CuppingSessionChecksum(long checksum) {
        this.checksum = checksum;
    }

    public CuppingSessionChecksum(long checksum, UUID uidUser) {
        this.checksum = checksum;
        this.uidUser = uidUser;
    }
    

    public long getChecksum() {
        return checksum;
    }

    public void setChecksum(long checksum) {
        this.checksum = checksum;
    }

    public UUID getUidUser() {
        return uidUser;
    }

    public void setUidUser(UUID uidUser) {
        this.uidUser = uidUser;
    }
}
