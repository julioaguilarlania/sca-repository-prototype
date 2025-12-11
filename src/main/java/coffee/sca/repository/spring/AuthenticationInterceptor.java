package coffee.sca.repository.spring;

import coffee.sca.repository.daos.UserAccessDao;
import coffee.sca.repository.entities.UserAccess;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 *
 * @author jaguilar
 */
@Component
public class AuthenticationInterceptor implements HandlerInterceptor {

    public final static String UID_HEADER = "X-SCA-UID";
    public final static String APP_HEADER = "X-SCA-APP";
    public final static String UID_ATTRIBUTE = "USER_UID";
    public final static String ROLE_ATTRIBUTE = "ROLE";
    public final static String APP_ATTRIBUTE = "APPLICATION";
    
    private final static String AUTHORIZATION_HEADER = "Authorization";
    private final Logger LOGGER = LoggerFactory.getLogger(AuthenticationInterceptor.class);
    
    private UserAccessDao userRepository;

    public AuthenticationInterceptor(UserAccessDao userRepository) {
        this.userRepository = userRepository;
    }
    
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        LOGGER.debug("preHandle()");
        String path = request.getServletPath();
        LOGGER.trace("Path: {}", path);
        try {
            UserAccess user = getUser(request);
            if (user != null) {
                request.setAttribute(UID_ATTRIBUTE, user.getUidUser());
                request.setAttribute(ROLE_ATTRIBUTE, user.getRoleName().getName());
                if (APP_ATTRIBUTE.equals(user.getRoleName().getName())) {
                    request.setAttribute(APP_ATTRIBUTE, user.getName());
                }
            }
            LOGGER.trace("User {} with role {} found", user.getUidUser(), user.getRoleName().getName());
            return true;
        } catch(AuthorizationException aex) {
            response.addHeader("ERROR", aex.getMessage());
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            return false;
        } 
    }
    
    
    
    public UserAccess getUser(HttpServletRequest request) throws AuthorizationException {
        LOGGER.debug("getUser()");
        String authHeader = request.getHeader(AUTHORIZATION_HEADER);
        if (authHeader == null || !authHeader.trim().startsWith("Bearer ")) {
            throw new AuthorizationException("Authorization header not present or malformed");
        }
        String authToken = authHeader.split(" ")[1];
        LOGGER.trace("Token: {}", authToken);
        List<UserAccess> users = userRepository.findByAccessToken(authToken);
        if (users.isEmpty()) {
            throw new AuthorizationException("Access token not recognized or expired");
        }
        UserAccess user = users.get(0);
        if ((new Date()).after(user.getAccessTokenExpiration())) {
            throw new AuthorizationException("Access token not recognized or expired");
        }
        
        if (!"ACTIVE".equals(user.getStatus())) {
            LOGGER.trace("User has role: {}", user.getRoleName().getName());
            throw new AuthorizationException("User is not active");
        }
        if (user.getRoleName() == null || !StringUtils.hasText(user.getRoleName().getName())) {
            LOGGER.trace("User has no role");
            throw new AuthorizationException("User has no role");
        }
        
        return user;
    }
}
