package coffee.sca.repository.daos;

import coffee.sca.repository.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author jaguilar
 */
public interface RoleDao extends JpaRepository<Role, String>{
    
}
