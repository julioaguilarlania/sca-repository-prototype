package coffee.sca.repository.daos;

import coffee.sca.repository.entities.AssessmentPhysical;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author jaguilar
 */
public interface AssessmentPhysicalDao extends JpaRepository<AssessmentPhysical, UUID>{
    
}
