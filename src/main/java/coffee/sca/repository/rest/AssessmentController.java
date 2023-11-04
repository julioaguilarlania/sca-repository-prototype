package coffee.sca.repository.rest;

import coffee.sca.repository.dtos.AssessmentDto;
import coffee.sca.repository.dtos.CoffeeSampleDto;
import coffee.sca.repository.dtos.CupperDto;
import io.swagger.v3.oas.annotations.Operation;
import java.util.Collections;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author jaguilar
 */
@RestController
@RequestMapping("/api")
public class AssessmentController {
    
    /*
    @GetMapping("/cupper/assessments")
    @Operation(
            description = "Obtain all the assessments made by a cupper"
    )
    public List<AssessmentDto> getAssessmentsByCupper(@RequestBody CupperDto cupper) {
        return Collections.EMPTY_LIST;
    }
    */
    
    @GetMapping("/sample/assessments")
    @Operation(
            description = "Obtain all the assessments of a coffee sample"
    )
    public List<AssessmentDto> getAssessmentsBySample(@RequestBody CoffeeSampleDto sample) {
        return Collections.EMPTY_LIST;
    }
    
}
