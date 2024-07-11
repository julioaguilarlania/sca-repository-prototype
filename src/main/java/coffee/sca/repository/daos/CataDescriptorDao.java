package coffee.sca.repository.daos;

import coffee.sca.repository.entities.CataDescriptor;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author jaguilar
 */
public interface CataDescriptorDao extends JpaRepository<CataDescriptor, Integer>{

    @Query(value = "SELECT cata_id FROM cata_descriptor WHERE UPPER(category)"
            + " LIKE UPPER(:cat) AND UPPER(descriptor) LIKE UPPER(:desc) AND api_version = :apiVersion",
            nativeQuery = true)
    public List<Long> findByCategoryAndDescriptor(
            @Param("cat")String section, @Param("desc")String value, @Param("apiVersion") Integer apiVersion);
}
