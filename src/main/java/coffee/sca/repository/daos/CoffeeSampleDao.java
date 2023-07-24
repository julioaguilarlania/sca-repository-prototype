package coffee.sca.repository.daos;

import coffee.sca.repository.entities.CoffeeSample;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author jaguilar
 */
public interface CoffeeSampleDao extends JpaRepository<CoffeeSample, UUID> {
    
}
