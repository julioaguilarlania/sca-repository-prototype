package coffee.sca.repository.daos;

import coffee.sca.repository.entities.Certifications;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Jaguilar
 */
public interface CertificationsDao extends JpaRepository<Certifications, UUID>{
    
}
