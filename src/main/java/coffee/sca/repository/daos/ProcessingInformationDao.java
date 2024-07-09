package coffee.sca.repository.daos;

import coffee.sca.repository.entities.ProcessingInformation;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Jaguilar
 */
public interface ProcessingInformationDao extends JpaRepository<ProcessingInformation, UUID>{
    
}
