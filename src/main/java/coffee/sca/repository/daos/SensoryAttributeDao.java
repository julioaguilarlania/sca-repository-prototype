package coffee.sca.repository.daos;

import coffee.sca.repository.entities.SensoryAttribute;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 *
 * @author jaguilar
 */
public interface SensoryAttributeDao extends JpaRepository<SensoryAttribute, String>{

    @Query(value = "SELECT DISTINCT name FROM sensory_attribute", nativeQuery = true)
    public List<String> getNames();
    
}
