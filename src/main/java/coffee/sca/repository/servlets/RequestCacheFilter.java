package coffee.sca.repository.servlets;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;

/**
 *
 * @author Jaguilar
 */
@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class RequestCacheFilter extends OncePerRequestFilter {

    private static final Logger LOGGER = LoggerFactory.getLogger(RequestCacheFilter.class);
    
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        LOGGER.trace("doFilter");
        ContentCachingRequestWrapper wrappedRequest = new ContentCachingRequestWrapper(request);
        wrappedRequest.getInputStream(); 
        filterChain.doFilter(wrappedRequest, response);
    }
    
}
