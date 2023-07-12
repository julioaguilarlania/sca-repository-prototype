package coffee.sca.repository.rest;

import coffee.sca.repository.dtos.CuppingSessionDto;
import io.swagger.v3.oas.annotations.Operation;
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
public class CuppingSessionController {

    @PostMapping(value="/tasting_session/")
    @Operation(
            description = "Upload the full information of a Tasting Session",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description="Full JSON description of the Tasting Session. See Schemas section for details of the expected attributes.",
                    required = true
            )
            )
    public ResponseEntity uploadTastingSession(@RequestBody CuppingSessionDto tastingSession) {
        return ResponseEntity.ok(null);
    }
}
