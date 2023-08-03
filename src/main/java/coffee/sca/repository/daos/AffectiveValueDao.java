package coffee.sca.repository.daos;

import coffee.sca.repository.entities.AffectiveValue;
import coffee.sca.repository.entities.AffectiveValuePk;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author jaguilar
 */
public interface AffectiveValueDao extends JpaRepository<AffectiveValue, AffectiveValuePk>{
    
}
