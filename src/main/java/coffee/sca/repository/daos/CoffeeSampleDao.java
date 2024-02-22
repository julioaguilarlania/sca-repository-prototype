package coffee.sca.repository.daos;

import coffee.sca.repository.entities.CoffeeSample;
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
public interface CoffeeSampleDao extends JpaRepository<CoffeeSample, UUID> {
    
    @Query(value="SELECT DISTINCT cs.uid_sample, cs.sample_date, cs.sample_number,"
            + " cs.sample_identifier, cs.sample_weight, cs.sample_type,"
            + " cs.sample_description, cs.producer_name, cs.producer_info,"
            + " cs.extended_information,"
            + " cs.uid_session, sess.session_date, sess.session_notes, sess.cup_description FROM coffee_sample cs"
            + " JOIN assessment_physical ap ON cs.uid_sample = ap.uid_sample"
            + " JOIN cupping_session sess ON cs.uid_session = sess.uid_session"
            + " WHERE ap.assessment_date >= :begin AND ap.assessment_date <= :end"
            + " ORDER BY cs.sample_date", 
            nativeQuery = true)
    List<Object[]> getSamplesByPeriod(
            @Param("begin") LocalDate begin, 
            @Param("end") LocalDate end);
}
