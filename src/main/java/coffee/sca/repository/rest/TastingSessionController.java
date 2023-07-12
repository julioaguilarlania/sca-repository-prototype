package coffee.sca.repository.rest;

import coffee.sca.repository.dtos.CuppingSessionDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author jaguilar
 */
@RestController
@RequestMapping("/api")
public class TastingSessionController {

    @PostMapping(value="/tasting_session/")
    public ResponseEntity uploadTastingSession(@RequestBody CuppingSessionDto tastingSession) {
        return ResponseEntity.ok(null);
    }
}
