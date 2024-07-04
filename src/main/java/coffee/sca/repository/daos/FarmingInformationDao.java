package coffee.sca.repository.daos;

import coffee.sca.repository.entities.FarmingInformation;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author jc_ag
 */
public interface FarmingInformationDao extends JpaRepository<FarmingInformation, UUID>{
    
}
