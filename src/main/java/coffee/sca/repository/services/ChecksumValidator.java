package coffee.sca.repository.services;

import coffee.sca.repository.daos.CuppingSessionChecksumDao;
import coffee.sca.repository.entities.CuppingSessionChecksum;
import coffee.sca.repository.rest.AuthenticationInterceptor;
import coffee.sca.repository.rest.ChecksumInterceptor;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.UUID;
import net.jpountz.xxhash.XXHash64;
import net.jpountz.xxhash.XXHashFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.util.ContentCachingRequestWrapper;

/**
 *
 * @author Jaguilar
 */
@Component
public class ChecksumValidator {
    
    private static final Logger LOGGER = LoggerFactory.getLogger(ChecksumValidator.class);
    private static final XXHash64 hasher;
    private static final int HASH_SEED = 0x9648b18d; // Fixed seed is necessary for consistent hashes
    
    static {
        XXHashFactory factory = XXHashFactory.fastestInstance();
        hasher = factory.hash64();
    }
    
    private final CuppingSessionChecksumDao cscsDao;

    public ChecksumValidator(CuppingSessionChecksumDao cscsDao) {
        this.cscsDao = cscsDao;
    }
    
    public final static String DUPLICATE_BODY_ATTRIBUTE = "DUPLICATE_BODY";
   
    public boolean isDuplicate(HttpServletRequest request) throws Exception {
        LOGGER.trace("preHandle");
        if (request instanceof ContentCachingRequestWrapper wrapper) {
            byte[] requestData = wrapper.getContentAsByteArray();
            long requestHash = hasher.hash(requestData, 0, requestData.length, HASH_SEED);
            LOGGER.trace("request hash = {}, from {} bytes", requestHash, requestData.length);
            var cscs = cscsDao.findById(requestHash);
            UUID userUid = (UUID) request.getAttribute(AuthenticationInterceptor.UID_ATTRIBUTE);
            if (cscs.isPresent()) {
                LOGGER.trace("Duplicate session from user {}", String.valueOf(userUid));
                return true;
            }
            else {
                cscsDao.save(new CuppingSessionChecksum(requestHash, userUid));
            }
            
            return false;            
        }
        else {
            LOGGER.trace("Unwrapped request");
            return false;
        }
    }

}
