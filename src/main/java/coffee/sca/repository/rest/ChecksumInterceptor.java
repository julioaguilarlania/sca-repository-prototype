package coffee.sca.repository.rest;

import coffee.sca.repository.daos.CuppingSessionChecksumDao;
import coffee.sca.repository.entities.CuppingSessionChecksum;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.UUID;
import net.jpountz.xxhash.XXHash64;
import net.jpountz.xxhash.XXHashFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.util.ContentCachingRequestWrapper;

/**
 *
 * @author Jaguilar
 */
@Component
public class ChecksumInterceptor implements HandlerInterceptor {

    private static final Logger LOGGER = LoggerFactory.getLogger(ChecksumInterceptor.class);
    private static final XXHash64 hasher;
    private static final int HASH_SEED = 0x9648b18d; // Fixed seed is necessary for consistent hashes
    
    static {
        XXHashFactory factory = XXHashFactory.fastestInstance();
        hasher = factory.hash64();
    }
    
    private CuppingSessionChecksumDao cscsDao;

    public ChecksumInterceptor(CuppingSessionChecksumDao cscsDao) {
        this.cscsDao = cscsDao;
    }
    
    
    
    public final static String DUPLICATE_BODY_ATTRIBUTE = "DUPLICATE_BODY";
   
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        LOGGER.trace("preHandle");
        if (request instanceof ContentCachingRequestWrapper wrapper) {
            byte[] requestData = wrapper.getContentAsByteArray();
            long requestHash = hasher.hash(requestData, 0, requestData.length, HASH_SEED);
            LOGGER.trace("request hash = {}, from {} bytes", requestHash, requestData.length);
            var cscs = cscsDao.findById(requestHash);
            if (cscs.isPresent()) {
                request.setAttribute(DUPLICATE_BODY_ATTRIBUTE, Boolean.TRUE);
            }
            else {
                Object obj = request.getAttribute(AuthenticationInterceptor.UID_ATTRIBUTE);
                if (obj != null && obj instanceof UUID uidUser) {
                    cscsDao.save(new CuppingSessionChecksum(requestHash, uidUser));
                }
                cscsDao.save(new CuppingSessionChecksum(requestHash));
            }
            
            return true;            
        }
        else {
            LOGGER.trace("Unwrapped request");
            return false;
        }
    }
 
    
}
