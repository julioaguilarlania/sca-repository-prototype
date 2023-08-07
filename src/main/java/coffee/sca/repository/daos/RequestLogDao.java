package coffee.sca.repository.daos;

import coffee.sca.repository.entities.RequestLog;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author jaguilar
 */
public interface RequestLogDao extends JpaRepository<RequestLog, Integer>{
    
}
