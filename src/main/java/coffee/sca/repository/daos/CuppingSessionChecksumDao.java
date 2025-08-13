package coffee.sca.repository.daos;

import coffee.sca.repository.entities.CuppingSessionChecksum;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Jaguilar
 */
public interface CuppingSessionChecksumDao extends JpaRepository<CuppingSessionChecksum, Long> {
    
}
