package coffee.sca.repository.services;

import coffee.sca.repository.daos.RoleDao;
import coffee.sca.repository.daos.SourceDataProviderDao;
import coffee.sca.repository.daos.UserAccessDao;
import coffee.sca.repository.entities.Role;
import coffee.sca.repository.entities.SourceDataProvider;
import coffee.sca.repository.entities.UserAccess;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

/**
 *
 * @author jaguilar
 */
@Service
public class UserAccessService {
    
    private UserAccessDao userAccessRepository;
    private RoleDao roleRepository;
    private SourceDataProviderDao sourceDataProviderRepository;

    public UserAccessService(UserAccessDao userAccessRepository, RoleDao roleRepository, SourceDataProviderDao sourceDataProviderRepository) {
        this.userAccessRepository = userAccessRepository;
        this.roleRepository = roleRepository;
        this.sourceDataProviderRepository = sourceDataProviderRepository;
    }

    public UserAccess registerUser(UserAccess user) {
        List<UserAccess> previousUsers = userAccessRepository.findByName(user.getName());
        previousUsers.addAll(userAccessRepository.findByEmail(user.getEmail()));
        if (!previousUsers.isEmpty()) {
            throw new RuntimeException("User with same name or email previously registered");
        }
        
        Optional<Role> opRole = roleRepository.findById(user.getRoleName().getName());
        if (opRole.isEmpty()) {
            throw new RuntimeException("Role name not existing");
        }
        user.setStatus("REQUEST");
        
        user = userAccessRepository.save(user);
        if ("APPLICATION".equals(user.getRoleName())) {
            SourceDataProvider sdp = new SourceDataProvider();
            sdp.setName(user.getName());
            sdp.setDescription(user.getEmail());
            sourceDataProviderRepository.save(sdp);
        }
        return user;
    }
}
