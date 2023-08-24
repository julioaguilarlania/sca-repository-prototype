package coffee.sca.repository.daos;

import coffee.sca.repository.entities.CoffeeLot;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author jaguilar
 */
public interface CoffeeLotDao extends JpaRepository<CoffeeLot, UUID>{
    
}
