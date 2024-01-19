package coffee.sca.repository.daos;

import coffee.sca.repository.entities.DescriptiveCata;
import coffee.sca.repository.entities.DescriptiveCataPk;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Jaguilar
 */
public interface DescriptiveCataDao extends JpaRepository<DescriptiveCata, DescriptiveCataPk>{
    
}
