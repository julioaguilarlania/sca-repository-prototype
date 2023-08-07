package coffee.sca.repository.daos;

import coffee.sca.repository.entities.OperationLog;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author jaguilar
 */
public interface OperationLogDao extends JpaRepository<OperationLog, Integer>{
    
}
