package coffee.sca.repository.daos;

import coffee.sca.repository.entities.UserAccess;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author JulioAguilar
 */
public interface UserAccessDao extends JpaRepository<UserAccess, UUID> {
    List<UserAccess> findByName(String name);
    List<UserAccess> findByEmail(String email);
    List<UserAccess> findByNameContainingIgnoreCase(String name);
    List<UserAccess> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(String name, String email);
    List<UserAccess> findByStatus(String status);
    List<UserAccess> findByAccessToken(String token);
}
