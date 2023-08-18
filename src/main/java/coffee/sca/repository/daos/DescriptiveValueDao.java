package coffee.sca.repository.daos;

import coffee.sca.repository.entities.DescriptiveValue;
import coffee.sca.repository.entities.DescriptiveValuePk;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author jaguilar
 */
public interface DescriptiveValueDao extends JpaRepository<DescriptiveValue, DescriptiveValuePk>{
    
}
