package coffee.sca.repository.services;

import coffee.sca.repository.dtos.AssessmentAffectiveSectionDto;
import coffee.sca.repository.dtos.AssessmentDescriptiveSectionDto;
import coffee.sca.repository.dtos.AssessmentDto;
import coffee.sca.repository.dtos.AssessmentPhysicalSectionDto;
import coffee.sca.repository.dtos.CuppingSessionDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;


/**
 *
 * @author Jaguilar
 */
@Component
public class CuppingSessionValidator {

    Logger LOGGER = LoggerFactory.getLogger(CuppingSessionValidator.class);
    
    public CuppingSessionDto clean(CuppingSessionDto session) {
        LOGGER.trace("clean session()");
        try {
            int numAssessments = session.getAssessments() == null ? 0 : session.getAssessments().size();
            LOGGER.trace("{} assessments", numAssessments);
            CuppingSessionDto validData = (CuppingSessionDto) session.clone();
            int numCloneAssessments = validData.getAssessments() == null ? 0 : validData.getAssessments().size();
            LOGGER.trace("{} assessments after clone", numCloneAssessments);
            validData.getAssessments().stream().forEach(CuppingSessionValidator.this::clean);
            return validData;
        }
        catch(CloneNotSupportedException cnse) {
            LOGGER.warn("Error cloning", cnse);
            return null;
        }
    }
    
    private void clean(AssessmentDto assessment) {
        LOGGER.trace("clean assessment for sample: {}", assessment.getSampleId());
        boolean hasValidData = false;
        if (assessment.getPhysicalSection() != null) {
            AssessmentPhysicalSectionDto physSection = assessment.getPhysicalSection();
            if (physSection.hasValidData()) {
                hasValidData = true;
            }
            else {
                assessment.setPhysicalSection(null);
                LOGGER.trace("Physical section without data");
            }
        }
        else {
            LOGGER.trace("Assessment without physical section");
        }
        
        if (assessment.getAffectiveSection() != null) {
            AssessmentAffectiveSectionDto affSection = assessment.getAffectiveSection();
            if (affSection.hasValidData()) {
                hasValidData = true;
            }
            else {
                assessment.setAffectiveSection(null);
                LOGGER.trace("Affective section without data");
            }
        }
        else {
            LOGGER.trace("Assessment without affective section");
        }
        
        if (assessment.getDescriptiveSection() != null) {
            AssessmentDescriptiveSectionDto descSection = assessment.getDescriptiveSection();
            if (descSection.hasValidData()) {
                hasValidData = true;
            }
            else {
                assessment.setDescriptiveSection(null);
                LOGGER.trace("Descriptive section without data");
            }
        }
        else {
            LOGGER.trace("Assessment without descriptive section");
        }
        
        if (!hasValidData) {
            LOGGER.warn("Assesment without data");
        }
    }
}
