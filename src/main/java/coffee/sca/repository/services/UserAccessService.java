package coffee.sca.repository.services;

import coffee.sca.repository.daos.RoleDao;
import coffee.sca.repository.daos.SourceDataProviderDao;
import coffee.sca.repository.daos.UserAccessDao;
import coffee.sca.repository.dtos.AccessToken;
import coffee.sca.repository.dtos.AuthRequestDto;
import coffee.sca.repository.entities.Role;
import coffee.sca.repository.entities.SourceDataProvider;
import coffee.sca.repository.entities.UserAccess;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.time.ZonedDateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

/**
 *
 * @author jaguilar
 */
@Service
public class UserAccessService {
    
    private final static Logger LOGGER = LoggerFactory.getLogger(UserAccessService.class);
    
    private UserAccessDao userAccessRepository;
    private RoleDao roleRepository;
    private SourceDataProviderDao sourceDataProviderRepository;

    public UserAccessService(UserAccessDao userAccessRepository, RoleDao roleRepository, SourceDataProviderDao sourceDataProviderRepository) {
        this.userAccessRepository = userAccessRepository;
        this.roleRepository = roleRepository;
        this.sourceDataProviderRepository = sourceDataProviderRepository;
    }

    @Transactional
    public UserAccess registerUser(UserAccess user) {
        List<UserAccess> previousUsers = userAccessRepository.findByName(user.getName());
        previousUsers.addAll(userAccessRepository.findByEmail(user.getEmail()));
        if (!previousUsers.isEmpty()) {
            throw new RuntimeException("User with same name or email previously registered");
        }
        
        Optional<Role> opRole = roleRepository.findById(user.getRoleName().getName());
        if (opRole.isEmpty()) {
            throw new RuntimeException("Role name does not exist");
        }
        user.setStatus("REQUEST");
        
        user = userAccessRepository.save(user);
        if ("APPLICATION".equals(user.getRoleName().getName())) {
            SourceDataProvider sdp = new SourceDataProvider();
            sdp.setName(user.getName());
            sdp.setDescription(user.getEmail());
            sourceDataProviderRepository.save(sdp);
        }
        return user;
    }
    
    PasswordEncoder passEncoder = new BCryptPasswordEncoder();
    public AccessToken createAccessToken(AuthRequestDto request) {
        LOGGER.debug("createAccessToken({})", request.getEmail());
        List<UserAccess> users = userAccessRepository.findByEmail(request.getEmail());
        if (users.isEmpty() || !StringUtils.hasText(request.getAccessKey())) {
            throw new RuntimeException("Wrong user or access key");
        }

        UserAccess user = users.get(0);
        LOGGER.trace("User {} found", user.getUidUser().toString());
        if (!passEncoder.matches(request.getAccessKey(), user.getAccessKey())) {
            throw new RuntimeException("Wrong user or access key");            
        }

        AccessToken token = new AccessToken();
        token.setCreationDate(new Date());
        token.setExpiration(60);
        token.setExpirationInMinutes(60);
        token.setToken(generateToken());

        Calendar cal = Calendar.getInstance();
        cal.setTime(token.getCreationDate());
        cal.add(Calendar.MINUTE, 60);
        
        token.setExpirationDate(cal.getTime());
        
        user.setAccessToken(token.getToken());
        user.setAccessTokenExpiration(cal.getTime());
        user.setLastLogin(ZonedDateTime.now());
        userAccessRepository.save(user);

        return token;
    }
    
    private static final SecureRandom srand = new SecureRandom();
    private static final Base64.Encoder encoder = Base64.getUrlEncoder();
    private String generateToken() {
        byte[] randomBytes = new byte[32];
        srand.nextBytes(randomBytes);
        return encoder.encodeToString(randomBytes);
    }

    public UserAccess setRandomAccessKey(String id) {
        Optional<UserAccess> opUser = userAccessRepository.findById(UUID.fromString(id));
        if (opUser.isEmpty()) {
            throw new RuntimeException("No user found");
        }

        UserAccess user = opUser.get();
        String newKey = generateToken();
        newKey = newKey.substring(0,newKey.length()-2);
        user.setAccessKey(passEncoder.encode(newKey));
        user.setStatus("ACTIVE");
        userAccessRepository.saveAndFlush(user);
        LOGGER.trace("key:{}", user.getAccessKey());
        user.setTemp(newKey);
        return user;
    }

}
