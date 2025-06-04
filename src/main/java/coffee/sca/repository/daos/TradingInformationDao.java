package coffee.sca.repository.daos;

import coffee.sca.repository.entities.TradingInformation;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Jaguilar
 */
public interface TradingInformationDao extends JpaRepository<TradingInformation, UUID>{
    
}
