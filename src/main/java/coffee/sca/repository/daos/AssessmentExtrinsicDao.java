package coffee.sca.repository.daos;


import coffee.sca.repository.entities.AssessmentExtrinsic;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;


/**
 *
 * @author jaguilar
 */
public interface AssessmentExtrinsicDao extends JpaRepository<AssessmentExtrinsic, UUID>{
    
}
