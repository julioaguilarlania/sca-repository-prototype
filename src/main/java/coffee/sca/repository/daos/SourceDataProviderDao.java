package coffee.sca.repository.daos;

import coffee.sca.repository.entities.SourceDataProvider;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author jaguilar
 */
public interface SourceDataProviderDao extends JpaRepository<SourceDataProvider, Integer>{
    List<SourceDataProvider> findByName(String name);
}
