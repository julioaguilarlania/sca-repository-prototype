package coffee.sca.repository.daos;

import coffee.sca.repository.entities.AssessmentCatas;
import coffee.sca.repository.entities.DescriptiveCata;
import coffee.sca.repository.entities.DescriptiveCataPk;
import java.util.Date;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author Jaguilar
 */
public interface DescriptiveCataDao extends JpaRepository<DescriptiveCata, DescriptiveCataPk>{
    
    @Query(value = "SELECT dc.uid_assessment, string_agg(CAST (dc.cata_id AS VARCHAR),',' order by dc.cata_id)" +
        " FROM descriptive_cata dc" +
        " JOIN assessment_physical ap ON dc.uid_assessment = ap.uid_assessment" +
        " WHERE :begin < ap.assessment_date  AND ap.assessment_date < :end" +
        " GROUP BY dc.uid_assessment", nativeQuery = true)
    List<AssessmentCatas> getAssessmentsCatas(
            @Param("begin") Date begin,
            @Param("end") Date end
    );
}
