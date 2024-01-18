package coffee.sca.repository.daos;

import coffee.sca.repository.entities.CuppingSession;
import coffee.sca.repository.entities.VSessionsCount;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author jaguilar
 */
public interface CuppingSessionDao extends JpaRepository<CuppingSession, UUID>{
    
    @Query(value = "SELECT aa.*, da.* FROM vw_descriptive_assessment da" +
" JOIN vw_affective_assessment aa ON da.uid_assessment = aa.uid_assessment" +
" WHERE :begin <= da.assessment_date AND da.assessment_date <= :end ORDER BY da.assessment_date", nativeQuery = true)
    List<Object[]> getAssessmentsByPeriod(
            @Param("begin") LocalDate periodBeginning, 
            @Param("end") LocalDate periodEnding);
}
