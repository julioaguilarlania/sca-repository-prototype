package coffee.sca.repository.daos;

import coffee.sca.repository.entities.JsonBody_Session;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Jaguilar
 */
public interface JsonBody_SessionDao extends JpaRepository<JsonBody_Session, Long>{
    
}
