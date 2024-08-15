package coffee.sca.repository.daos;

import coffee.sca.repository.entities.Cupper;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author jaguilar
 */
public interface CupperDao extends JpaRepository<Cupper, UUID>{

    public List<Cupper> findById(String id);
    
}
