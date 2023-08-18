package coffee.sca.repository.daos;

import coffee.sca.repository.entities.AssessmentDescriptive;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author jaguilar
 */
public interface AssessmentDescriptiveDao extends JpaRepository<AssessmentDescriptive, UUID>{
    
}
