package coffee.sca.repository.daos;

import coffee.sca.repository.entities.CataDescriptor;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author jaguilar
 */
public interface CataDescriptorDao extends JpaRepository<CataDescriptor, Integer>{
    
}
