package coffee.sca.repository.daos;

import coffee.sca.repository.entities.CuppingSession;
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
    
    @Query(value = "SELECT * FROM vw_full_assessment"
            + " WHERE :begin <= assessment_date AND assessment_date <= :end"
            + " ORDER BY assessment_date",
            nativeQuery = true)
    List<Object[]> getAssessmentsByPeriod(
            @Param("begin") LocalDate periodBeginning, 
            @Param("end") LocalDate periodEnding);
}
