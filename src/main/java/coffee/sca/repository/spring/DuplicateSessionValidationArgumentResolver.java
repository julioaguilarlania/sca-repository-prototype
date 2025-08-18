package coffee.sca.repository.spring;

import coffee.sca.repository.daos.CuppingSessionChecksumDao;
import coffee.sca.repository.entities.CuppingSessionChecksum;
import coffee.sca.repository.rest.AuthenticationInterceptor;
import org.springframework.core.MethodParameter;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.ModelAndViewContainer;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import java.nio.charset.StandardCharsets;
import java.time.ZonedDateTime;
import java.util.Optional;
import java.util.UUID;
import net.jpountz.xxhash.XXHash64;
import net.jpountz.xxhash.XXHashFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.StreamUtils;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;


public class DuplicateSessionValidationArgumentResolver implements HandlerMethodArgumentResolver {
    private static final Logger LOGGER = LoggerFactory.getLogger(DuplicateSessionValidationArgumentResolver.class);
    private static final XXHash64 hasher;
    private static final int HASH_SEED = 0x9648b18d; // Fixed seed is necessary for consistent hashes
    
    static {
        XXHashFactory factory = XXHashFactory.fastestInstance();
        hasher = factory.hash64();
    }
    
    private final ObjectMapper objectMapper;
    private final CuppingSessionChecksumDao cscsDao;

    public DuplicateSessionValidationArgumentResolver(ObjectMapper objectMapper, CuppingSessionChecksumDao cscsDao) {
        this.objectMapper = objectMapper;
        this.cscsDao = cscsDao;
    }

    
    
    @Override
    public boolean supportsParameter(MethodParameter methodParameter) {
        return methodParameter.getParameterAnnotation(NonDuplicateSession.class) != null;
    }
     
    @Override
    public Object resolveArgument(MethodParameter methodParameter, ModelAndViewContainer modelAndViewContainer, NativeWebRequest nativeWebRequest, WebDataBinderFactory webDataBinderFactory) throws Exception {
        LOGGER.trace("resolveArgument");
        HttpServletRequest httpServletRequest = nativeWebRequest.getNativeRequest(HttpServletRequest.class);
        String jsonPayload = StreamUtils.copyToString(httpServletRequest.getInputStream(), StandardCharsets.UTF_8);
     
        byte[] requestData = jsonPayload.getBytes("UTF-8");
        
        long requestHash = hasher.hash(requestData, 0, requestData.length, HASH_SEED);
        LOGGER.trace("request hash = {}, from {} bytes", requestHash, requestData.length);
        Optional<CuppingSessionChecksum> cscs = cscsDao.findById(requestHash);
        UUID userUid = (UUID) nativeWebRequest.getAttribute(AuthenticationInterceptor.UID_ATTRIBUTE, RequestAttributes.SCOPE_REQUEST);
     
        if (cscs.isPresent()) {
            CuppingSessionChecksum cs = cscs.get();
            cs.setCount(cs.getCount()+1);
            cs.setLastDatetime(ZonedDateTime.now());
            cscsDao.save(cs);
            LOGGER.trace("Duplicate session from user {}", String.valueOf(userUid));
            return null;
        }
        else {
            CuppingSessionChecksum cs = new CuppingSessionChecksum();
            cs.setChecksum(requestHash);
            cs.setUidUser(userUid);
            cs.setCount(1);
            cs.setLastDatetime(ZonedDateTime.now());
            cscsDao.save(cs);
            return objectMapper.treeToValue(objectMapper.readTree(jsonPayload), methodParameter.getParameterType());
        }
    }
}
