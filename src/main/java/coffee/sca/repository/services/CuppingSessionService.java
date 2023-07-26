package coffee.sca.repository.services;

import coffee.sca.repository.daos.AssessmentAffectiveDao;
import coffee.sca.repository.daos.AssessmentPhysicalDao;
import coffee.sca.repository.daos.CoffeeSampleDao;
import coffee.sca.repository.daos.CupperDao;
import coffee.sca.repository.daos.CuppingSessionDao;
import coffee.sca.repository.daos.SourceDataProviderDao;
import coffee.sca.repository.dtos.AssessmentDto;
import coffee.sca.repository.dtos.CuppingSessionDto;
import coffee.sca.repository.entities.AssessmentAffective;
import coffee.sca.repository.entities.AssessmentPhysical;
import coffee.sca.repository.entities.CoffeeSample;
import coffee.sca.repository.entities.Cupper;
import coffee.sca.repository.entities.CuppingSession;
import coffee.sca.repository.entities.SourceDataProvider;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author jaguilar
 */
@Service
public class CuppingSessionService {
    
    private static Logger LOGGER = LoggerFactory.getLogger(CuppingSessionService.class);
    
    ModelMapper mapper;
    CuppingSessionDao cuppingSessionRepository;
    CupperDao cupperRepository;
    CoffeeSampleDao sampleRepository;
    SourceDataProviderDao providerRepository;
    AssessmentPhysicalDao physicalRepository;
    AssessmentAffectiveDao affectiveRepository;

    public CuppingSessionService(ModelMapper mapper, CuppingSessionDao cuppingSessionRepository, CupperDao cupperRepository, CoffeeSampleDao sampleRepository, SourceDataProviderDao providerRepository, AssessmentPhysicalDao physicalRepository, AssessmentAffectiveDao affectiveRepository) {
        this.mapper = mapper;
        this.cuppingSessionRepository = cuppingSessionRepository;
        this.cupperRepository = cupperRepository;
        this.sampleRepository = sampleRepository;
        this.providerRepository = providerRepository;
        this.physicalRepository = physicalRepository;
        this.affectiveRepository = affectiveRepository;
    }

    
    
    @Transactional
    public CuppingSessionDto create(CuppingSessionDto cuppingSession) {
        LOGGER.debug("create CuppingSession");
        CuppingSession session = mapper.map(cuppingSession, CuppingSession.class);
        SourceDataProvider provider = providerRepository.findByName("APPONE").get(0);
        session.setDataprovider(provider);
        final CuppingSession session1 = this.cuppingSessionRepository.save(session);
        List<CoffeeSample> samples = cuppingSession.getSamples()
                .stream()
                .map(cs -> mapper.map(cs, CoffeeSample.class))
                .map(s -> {s.setSession(session1); s.setSampleDate(new Date()); ; return s;})
                .toList();
        sampleRepository.saveAll(samples);
        
        List<Cupper> cuppers = cuppingSession.getCuppers()
                .stream()
                .map(cp -> mapper.map(cp, Cupper.class))
                .toList();
        cupperRepository.saveAll(cuppers);
        
        for (AssessmentDto assessment : cuppingSession.getAssessments()) {
            String sampleId = assessment.getSampleId();
            Optional<CoffeeSample> savedSample = samples
                    .stream()
                    .filter(s -> sampleId.equals(s.getId()))
                    .findFirst();                    
            if (savedSample.isEmpty()) {
                throw new RuntimeException("Coffee sample with id " + sampleId + " not present in session");
            }
            String cupperId = assessment.getCupperId();
            Optional<Cupper> savedCupper = cuppers
                    .stream()
                    .filter(c -> cupperId.equals(c.getId()))
                    .findFirst();
            if (savedCupper.isEmpty()) {
                throw new RuntimeException("Cupper with id " + cupperId + " not present in session");
            }
            
            UUID uuidAssessment = UUID.randomUUID();
            if (assessment.getPhysicalSection() != null) {
                AssessmentPhysical assessmentPhysical = mapper.map(assessment.getPhysicalSection(), AssessmentPhysical.class);
                assessmentPhysical.setUidAssessment(uuidAssessment);
                assessmentPhysical.setUidSession(session1);
                assessmentPhysical.setUidSample(savedSample.get());
                assessmentPhysical.setUidCupper(savedCupper.get());
                assessmentPhysical.setAssessmentDate(session1.getSessionDate());
                assessmentPhysical.setAssessmentType(assessment.getAssessmentType());
                physicalRepository.save(assessmentPhysical);
            }
            
            if (assessment.getAffectiveSection() != null) {
                AssessmentAffective assessmentAffective = mapper.map(assessment.getAffectiveSection(), AssessmentAffective.class);
                assessmentAffective.setUidAssessment(uuidAssessment);
                assessmentAffective.setUidSession(session1);
                assessmentAffective.setUidSample(savedSample.get());
                assessmentAffective.setUidCupper(savedCupper.get());
                assessmentAffective.setAssessmentDate(session1.getSessionDate());
                assessmentAffective.setAssessmentType(assessment.getAssessmentType());
                affectiveRepository.save(assessmentAffective);
            }
        }
        
        return cuppingSession;
    }
}
