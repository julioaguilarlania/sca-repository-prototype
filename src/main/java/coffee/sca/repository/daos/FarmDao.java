package coffee.sca.repository.daos;

import coffee.sca.repository.entities.Farm;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author jaguilar
 */
public interface FarmDao extends JpaRepository<Farm, Integer>{
    
}
