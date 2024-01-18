package coffee.sca.repository.daos;

import coffee.sca.repository.entities.VSessionsCount;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author Jaguilar
 */
public interface SessionCountDao extends JpaRepository<VSessionsCount, String>{
        @Query(value = "SELECT sdp.name as provider_name, cs.total as sessions_count" +
                " FROM source_data_provider sdp" +
                " JOIN (SELECT COUNT(*) AS total, dataprovider_id FROM cupping_session" +
                "	WHERE :begin <= session_date AND session_date <= :end" +
                "	GROUP BY dataprovider_id) cs ON sdp.dataprovider_id = cs.dataprovider_id",
            nativeQuery = true)
    List<VSessionsCount> getCountsByProvider(
            @Param("begin") LocalDate periodBeginning, 
            @Param("end") LocalDate periodEnding);
}
