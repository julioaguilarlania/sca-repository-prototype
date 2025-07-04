package coffee.sca.repository.services;

import coffee.sca.repository.daos.AffectiveValueDao;
import coffee.sca.repository.daos.AssessmentAffectiveDao;
import coffee.sca.repository.daos.AssessmentDescriptiveDao;
import coffee.sca.repository.daos.AssessmentExtrinsicDao;
import coffee.sca.repository.daos.AssessmentPhysicalDao;
import coffee.sca.repository.daos.CataDescriptorDao;
import coffee.sca.repository.daos.CertificationsDao;
import coffee.sca.repository.daos.CoffeeLotDao;
import coffee.sca.repository.daos.CoffeeSampleDao;
import coffee.sca.repository.daos.CupperDao;
import coffee.sca.repository.daos.CuppingSessionDao;
import coffee.sca.repository.daos.DescriptiveCataDao;
import coffee.sca.repository.daos.DescriptiveValueDao;
import coffee.sca.repository.daos.FarmDao;
import coffee.sca.repository.daos.FarmingInformationDao;
import coffee.sca.repository.daos.ProcessingInformationDao;
import coffee.sca.repository.daos.SensoryAttributeDao;
import coffee.sca.repository.daos.SourceDataProviderDao;
import coffee.sca.repository.daos.TradingInformationDao;
import coffee.sca.repository.dtos.AffectiveValueDto;
import coffee.sca.repository.dtos.AssessmentDto;
import coffee.sca.repository.dtos.CupperDto;
import coffee.sca.repository.dtos.CuppingSessionDto;
import coffee.sca.repository.dtos.CuppingSessionIdsDto;
import coffee.sca.repository.dtos.DescriptiveCataValueDto;
import coffee.sca.repository.dtos.DescriptiveValueDto;
import coffee.sca.repository.entities.AffectiveValue;
import coffee.sca.repository.entities.AssessmentAffective;
import coffee.sca.repository.entities.AssessmentDescriptive;
import coffee.sca.repository.entities.AssessmentExtrinsic;
import coffee.sca.repository.entities.AssessmentPhysical;
import coffee.sca.repository.entities.CoffeeSample;
import coffee.sca.repository.entities.Cupper;
import coffee.sca.repository.entities.CuppingSession;
import coffee.sca.repository.entities.DescriptiveCata;
import coffee.sca.repository.entities.DescriptiveValue;
import coffee.sca.repository.entities.FarmingInformation;
import coffee.sca.repository.entities.ProcessingInformation;
import coffee.sca.repository.entities.SourceDataProvider;
import coffee.sca.repository.entities.TradingInformation;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.apache.catalina.util.StringUtil;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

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
    AffectiveValueDao affectiveValueRepository;
    AssessmentDescriptiveDao descriptiveRepository;
    DescriptiveValueDao descriptiveValueRepository;
    SensoryAttributeDao sensoryAttributeRepository;
    CataDescriptorDao cataDescriptorRepository;
    DescriptiveCataDao descriptiveCataRepository;
    AssessmentExtrinsicDao extrinsicRepository;
    CoffeeLotDao coffeeLotRepository;
    FarmDao farmRepository;
    CertificationsDao certificationsRepository;
    FarmingInformationDao farmingInfoRepository;
    ProcessingInformationDao processingInfoRepository;
    TradingInformationDao tradingInfoRepository;
    CuppingSessionValidator sessionValidator;
    

    public CuppingSessionService(ModelMapper mapper, 
            CuppingSessionDao cuppingSessionRepository, 
            CupperDao cupperRepository, 
            CoffeeSampleDao sampleRepository, 
            SourceDataProviderDao providerRepository, 
            AssessmentPhysicalDao physicalRepository, 
            AssessmentAffectiveDao affectiveRepository, 
            AffectiveValueDao affectiveValueRepository, 
            AssessmentDescriptiveDao descriptiveRepository, 
            DescriptiveValueDao descriptiveValueRepository, 
            SensoryAttributeDao sensoryAttributeRepository, 
            CataDescriptorDao cataDescriptorRepository, 
            DescriptiveCataDao descriptiveCataRepository,
            AssessmentExtrinsicDao extrinsicRepository,
            CoffeeLotDao coffeeLotRepository, 
            FarmDao farmRepository,
            CertificationsDao certsRepository,
            FarmingInformationDao farmingInfoRepository,
            ProcessingInformationDao processingInfoRepository,
            TradingInformationDao tradingInfoRepository,
            CuppingSessionValidator sessionValidator) {
        this.mapper = mapper;
        this.cuppingSessionRepository = cuppingSessionRepository;
        this.cupperRepository = cupperRepository;
        this.sampleRepository = sampleRepository;
        this.providerRepository = providerRepository;
        this.physicalRepository = physicalRepository;
        this.affectiveRepository = affectiveRepository;
        this.affectiveValueRepository = affectiveValueRepository;
        this.descriptiveRepository = descriptiveRepository;
        this.descriptiveValueRepository = descriptiveValueRepository;
        this.sensoryAttributeRepository = sensoryAttributeRepository;
        this.cataDescriptorRepository = cataDescriptorRepository;
        this.descriptiveCataRepository = descriptiveCataRepository;
        this.extrinsicRepository = extrinsicRepository;
        this.coffeeLotRepository = coffeeLotRepository;
        this.farmRepository = farmRepository;
        this.certificationsRepository = certsRepository;
        this.farmingInfoRepository = farmingInfoRepository;
        this.processingInfoRepository = processingInfoRepository;
        this.tradingInfoRepository = tradingInfoRepository;
        this.sessionValidator = sessionValidator;
    }

    
    @Transactional
    public OperationResult<CuppingSessionIdsDto> create(CuppingSessionDto cuppingSession) {
        LOGGER.debug("create CuppingSession");
        
        CuppingSessionDto validSession = sessionValidator.clean(cuppingSession);
        if (validSession == null) {
            throw new IllegalArgumentException("Session contains no valid data");
        }
        
        if (cuppingSession.getDate() == null) {
            throw new IllegalArgumentException("The session date is required");
        }
        OperationResult<CuppingSessionIdsDto> operResult = new OperationResult<>();
        ApiVersion apiVersion = checkApiVersion(cuppingSession);
        CuppingSession session = mapper.map(validSession, CuppingSession.class);
        SourceDataProvider provider = providerRepository.findByName(cuppingSession.getProviderId()).get(0);
        session.setDataprovider(provider);
        final CuppingSession session1 = this.cuppingSessionRepository.save(session);
        CuppingSessionIdsDto idsDto = new CuppingSessionIdsDto();
        idsDto.setUid(session1.getUidSession().toString());
        
        List<CoffeeSample> samples = cuppingSession.getSamples()
                .stream()
                .map(cs -> mapper.map(cs, CoffeeSample.class))
                .map(cs -> {LOGGER.trace("Sample: {},{}", cs.getId(),cs.getExtendedInformation());return cs;})
                .map(s -> {s.setSession(session1); s.setSampleDate(new Date()); return s;})
                .toList();
        sampleRepository.saveAll(samples);
        for (CoffeeSample cs : samples) {
            LOGGER.trace("Saved Sample: {}, {}, {}", cs.getId(),cs.getSampleIdentifier(), cs.getUidSample());
            idsDto.addSample(cs.getId(), cs.getUidSample().toString());
        }
        
        samples
                .stream()
                .map(cs -> {LOGGER.trace("Saved Sample: {},{}", cs.getId(),cs.getExtendedInformation());return cs;})
                .map(cs -> {idsDto.addSample(cs.getId(), cs.getUidSample().toString()); return cs;})
                .count();

        Collection<CupperDto> cuppersDto = cuppingSession.getCuppers();
        if (cuppersDto != null && !cuppersDto.isEmpty()) {
            List<Cupper> cuppers = cuppersDto
                    .stream()
                    .map(this::saveCupper)
                    .map(scp -> {idsDto.addCupper(scp.getId(), scp.getUidCupper().toString()); return scp;})
                    .toList();
        }
        
        for (AssessmentDto assessment : validSession.getAssessments()) {
            String sampleId = assessment.getSampleId();
            Optional<CoffeeSample> savedSample = samples
                    .stream()
                    .filter(s -> sampleId.equals(s.getId()))
                    .findFirst();                    
            if (savedSample.isEmpty()) {
                throw new RuntimeException("Coffee sample with id " + sampleId + " not present in session");
            }
            
            //String cupperId = assessment.getCupperId();
            Cupper anonCupper = new Cupper();
            anonCupper.setId("ANONYMOUS CUPPER");
            cupperRepository.save(anonCupper);
            
            UUID uuidAssessment = UUID.randomUUID();
            
            if (!StringUtils.hasText(assessment.getAssessmentType())) {
                assessment.setAssessmentType("NORMAL");
            }
            if (assessment.getPhysicalSection() != null) {
                AssessmentPhysical assessmentPhysical = mapper.map(assessment.getPhysicalSection(), AssessmentPhysical.class);
                assessmentPhysical.setUidAssessment(uuidAssessment);
                assessmentPhysical.setUidSession(session1);
                assessmentPhysical.setUidSample(savedSample.get());
                assessmentPhysical.setUidCupper(anonCupper);
                assessmentPhysical.setAssessmentDate(session1.getSessionDate());
                assessmentPhysical.setAssessmentType(assessment.getAssessmentType());
                physicalRepository.save(assessmentPhysical);
            }
            
            if (assessment.getAffectiveSection() != null) {
                AssessmentAffective assessmentAffective = mapper.map(assessment.getAffectiveSection(), AssessmentAffective.class);
                assessmentAffective.setUidAssessment(uuidAssessment);
                assessmentAffective.setUidSession(session1);
                assessmentAffective.setUidSample(savedSample.get());
                assessmentAffective.setUidCupper(anonCupper);
                assessmentAffective.setAssessmentDate(session1.getSessionDate());
                assessmentAffective.setAssessmentType(assessment.getAssessmentType());
                // TODO: Calculate score if appropiate
                if (assessmentAffective.getScore() == null) {
                    assessmentAffective.setScore(BigDecimal.ZERO);
                }
                
                final AssessmentAffective assessmentAffective1 = affectiveRepository.save(assessmentAffective);
                if (assessment.getAffectiveSection().getValues() != null) {
                    List<AffectiveValue> affValues = assessment.getAffectiveSection().getValues()
                            .stream()
                            .filter(affValue -> isValueRecognized(affValue, operResult))
                            .map(avd -> mapper.map(avd, AffectiveValue.class))
                            .map(av -> {
                                av.setUidAssessment(assessmentAffective1.getUidAssessment());
                                LOGGER.trace(av.toString());
                                return av;
                            })
                            .toList();
                    affectiveValueRepository.saveAll(affValues);
                }
            }
            
            
            if (assessment.getDescriptiveSection() != null) {
                AssessmentDescriptive assessmentDescriptive = mapper.map(assessment.getDescriptiveSection(), AssessmentDescriptive.class);
                assessmentDescriptive.setUidAssessment(uuidAssessment);
                assessmentDescriptive.setUidSession(session1);
                assessmentDescriptive.setUidSample(savedSample.get());
                assessmentDescriptive.setUidCupper(anonCupper);
                assessmentDescriptive.setAssessmentDate(session1.getSessionDate());
                assessmentDescriptive.setAssessmentType(assessment.getAssessmentType());
                final AssessmentDescriptive assessmentDescriptive1 = descriptiveRepository.save(assessmentDescriptive);
                if (assessment.getDescriptiveSection().getValues() != null) {
                    List<DescriptiveValue> descValues = assessment.getDescriptiveSection().getValues()
                            .stream()
                            .filter(descValue -> isValueRecognized(descValue, operResult))
                            .map(dvd -> mapper.map(dvd, DescriptiveValue.class))
                            .map(dv -> {
                                dv.setUidAssessment(assessmentDescriptive1.getUidAssessment());
                                LOGGER.trace(dv.toString());
                                return dv;
                            })
                            .toList();
                    descriptiveValueRepository.saveAll(descValues);
                }
                if (assessment.getDescriptiveSection().getCataValues() != null) {
                    LOGGER.trace("Processing CATA values");
                    List<DescriptiveCataValueDto> cataSections = assessment.getDescriptiveSection().getCataValues();
                    CataSearchResults cataIds = findCataIds(cataSections, apiVersion);
                    if (cataIds.getFoundIdsCount() > 0) {
                        LOGGER.trace("Found CATA ids: {}", cataIds.getFoundIds());
                        List<DescriptiveCata> descCatas = cataIds.getFoundIds()
                                .stream()
                                .map(idCata -> new DescriptiveCata(uuidAssessment, idCata))
                                .toList();
                        descriptiveCataRepository.saveAll(descCatas);
                    }
                }
                
            }
            
            if (assessment.getExtrinsicSection() != null) {
                AssessmentExtrinsic assessmentExtrinsic = mapper.map(assessment.getExtrinsicSection(), AssessmentExtrinsic.class);
                assessmentExtrinsic.setUidAssessment(uuidAssessment);
                assessmentExtrinsic.setUidSession(session1);
                assessmentExtrinsic.setUidSample(savedSample.get());
                assessmentExtrinsic.setUidCupper(anonCupper);
                assessmentExtrinsic.setAssessmentDate(session1.getSessionDate());
                assessmentExtrinsic.setAssessmentType(assessment.getAssessmentType());
                extrinsicRepository.save(assessmentExtrinsic);
                if (assessmentExtrinsic.getCertifications() != null) {
                    assessmentExtrinsic.getCertifications().setSampleId(savedSample.get().getUidSample());
                    certificationsRepository.save(assessmentExtrinsic.getCertifications());
                }
                if (assessmentExtrinsic.getFarmingInfo() != null) {
                    FarmingInformation farmingInfo = assessmentExtrinsic.getFarmingInfo();
                    boolean saveFarmingInfo = false;
                    if (StringUtils.hasText(farmingInfo.getCountry())) {
                        farmingInfo.setCountryAvailable(true);
                        saveFarmingInfo = true;
                    }
                    else {
                        farmingInfo.setCountryAvailable(false);
                    }
                    
                    if (StringUtils.hasText(farmingInfo.getRegion())) {
                        farmingInfo.setRegionAvailable(true);
                        saveFarmingInfo = true;
                    }
                    else {
                        farmingInfo.setRegionAvailable(false);
                    }
                    
                    if (StringUtils.hasText(farmingInfo.getFarmName())) {
                        farmingInfo.setFarmNameAvailable(true);
                        saveFarmingInfo = true;
                    }
                    else {
                        farmingInfo.setFarmNameAvailable(false);
                    }
                    
                    if (StringUtils.hasText(farmingInfo.getProducerName())) {
                        farmingInfo.setProducerNameAvailable(true);
                        saveFarmingInfo = true;
                    }
                    else {
                        farmingInfo.setProducerNameAvailable(false);
                    }
                    
                    if (StringUtils.hasText(farmingInfo.getSpecies())) {
                        farmingInfo.setRegionAvailable(true);
                        saveFarmingInfo = true;
                    }
                    else {
                        farmingInfo.setSpeciesAvailable(false);
                    }
                    
                    if (StringUtils.hasText(farmingInfo.getVarieties())) {
                        farmingInfo.setVarietiesAvailable(true);
                        saveFarmingInfo = true;
                    }
                    else {
                        farmingInfo.setVarietiesAvailable(false);
                    }
                    
                    if (farmingInfo.getHarvestDate()!= null) {
                        farmingInfo.setHarvestDateAvailable(true);
                        saveFarmingInfo = true;
                    }
                    else {
                        farmingInfo.setHarvestDateAvailable(false);
                    }
                    
                    if (StringUtils.hasText(farmingInfo.getOtherInfo())) {
                        farmingInfo.setOtherInformationAvailable(true);
                        saveFarmingInfo = true;
                    }
                    else {
                        farmingInfo.setOtherInformationAvailable(false);
                    }
                    
                    if (saveFarmingInfo) {
                        farmingInfo.setSampleId(savedSample.get().getUidSample());
                        farmingInfoRepository.save(farmingInfo);
                    }
                }
                
                if (assessmentExtrinsic.getProcessingInfo() != null) {
                    boolean saveProcessingInfo = false;
                    ProcessingInformation processingInfo = assessmentExtrinsic.getProcessingInfo();
                    
                    if (StringUtils.hasText(processingInfo.getDryMillName())) {
                        saveProcessingInfo = true;
                        processingInfo.setDryMillNameAvailable(true);
                    }
                    else {
                        processingInfo.setDryMillNameAvailable(false);
                    }
                    
                    if (StringUtils.hasText(processingInfo.getWetMillName())) {
                        saveProcessingInfo = true;
                        processingInfo.setWetMillNameAvailable(true);
                    }
                    else {
                        processingInfo.setWetMillNameAvailable(false);
                    }
                    
                    if (StringUtils.hasText(processingInfo.getOtherProcessorsInfo())) {
                        saveProcessingInfo = true;
                        processingInfo.setOtherProcessorsInfoAvailable(true);
                    }
                    else {
                        processingInfo.setOtherProcessorsInfoAvailable(false);
                    }
                    
                    if (StringUtils.hasText(processingInfo.getOtherProcessInfo())) {
                        saveProcessingInfo = true;
                        processingInfo.setOtherProcessInfoAvailable(true);
                    }
                    else {
                        processingInfo.setOtherProcessInfoAvailable(false);
                    }
                    
                    if (StringUtils.hasText(processingInfo.getWashProcessDescription())
                            || StringUtils.hasText(processingInfo.getNaturalProcessDescription())
                        ) {
                        saveProcessingInfo = true;
                    }
                    
                    if (saveProcessingInfo) {
                        processingInfo.setSampleId(savedSample.get().getUidSample());
                        processingInfoRepository.save(processingInfo);
                    }
                }
                
                if (assessmentExtrinsic.getTradingInfo() != null) {
                    boolean saveTradingInfo = false;
                    TradingInformation tradingInfo = assessmentExtrinsic.getTradingInfo();
                    
                    if (StringUtils.hasText(tradingInfo.getSizeGrade())) {
                        saveTradingInfo = true;
                        tradingInfo.setSizeGradeAvailable(true);
                    }
                    else {
                        tradingInfo.setSizeGradeAvailable(false);
                    }

                    if (StringUtils.hasText(tradingInfo.getICOmark())) {
                        saveTradingInfo = true;
                        tradingInfo.setICOMarkAvailable(true);
                    }
                    else {
                        tradingInfo.setICOMarkAvailable(false);
                    }
                    
                    if (StringUtils.hasText(tradingInfo.getOtherGrade())) {
                        saveTradingInfo = true;
                        tradingInfo.setOtherGradeAvailable(true);
                    }
                    else {
                        tradingInfo.setOtherGradeAvailable(false);
                    }
                    
                    if (StringUtils.hasText(tradingInfo.getOtherInfo())) {
                        saveTradingInfo = true;
                        tradingInfo.setOtherInfoAvailable(true);
                    }
                    else {
                        tradingInfo.setOtherInfoAvailable(false);
                    }
                    
                    
                    
                    if (saveTradingInfo) {
                        tradingInfo.setSampleId(savedSample.get().getUidSample());
                        tradingInfoRepository.save(tradingInfo);
                    }
                }
            }
        }
        
        operResult.setResult(idsDto);
        return operResult;
    }
    
    private Cupper saveCupper(CupperDto cdto) {
        LOGGER.trace("saveCupper: {}", cdto.getId());
        Cupper cupper = mapper.map(cdto, Cupper.class);
        String id = cupper.getId();
        // TODO: Implement unique ID verification
        cupper = cupperRepository.save(cupper);
        cupper.setId(id);//Recover id since its gets lost on saving
        return cupper;
    }

    private List<String> sensoryNames;
    private boolean isValueRecognized(AffectiveValueDto value, OperationResult operResult) {
        if (sensoryNames == null) {
            sensoryNames = sensoryAttributeRepository.getNames();
        }
        if (value == null) {
            operResult.addWarning("Affective values should not be empty");
            return false;
        }
        if (!StringUtils.hasText(value.getSensoryName())) {
            operResult.addWarning("Affective values should have a sensory name");
            return false;
        }
        if (!sensoryNames.contains(value.getSensoryName())) {
            operResult.addWarning("Affective value " + value.getSensoryName() + " is not recognized");
            return false;
        }
        if (value.getImpressionOfQuality() == null || value.getImpressionOfQuality() == 0) {
            operResult.addWarning(value.getSensoryName() + " impression of quality has to be in integer between 1 and 9. Value ignored");
            return false;
        }
        return true;
    }

    private boolean isValueRecognized(DescriptiveValueDto value, OperationResult operResult) {
        if (sensoryNames == null) {
            sensoryNames = sensoryAttributeRepository.getNames();
        }
        if (!sensoryNames.contains(value.getSensoryName())) {
            operResult.addWarning(value.getSensoryName() + " is not recognized");
            return false;
        }
        return true;
    }
    
    private CataSearchResults findCataIds(List<DescriptiveCataValueDto> cataValues, ApiVersion apiVersion) {
        CataSearchResults results = new CataSearchResults();
        for (DescriptiveCataValueDto section : cataValues) {
            for (String value : section.getValues()) {
                List<Long> idList = cataDescriptorRepository.findByCategoryAndDescriptor(section.getSection(), value, apiVersion.getNumber());
                if (idList != null && !idList.isEmpty()) {
                    LOGGER.trace("CATA {}/{} -> {}", section.getSection(), value, idList.get(0));
                    results.addFoundId(idList.get(0).intValue());
                }
                else {
                    LOGGER.trace("CATA {}/{} -> NOT FOUND", section.getSection(), value);
                    results.addNotFoundValue(section.getSection(), value);
                }
            }
        }
        LOGGER.trace("{} ids found, {} values ignored", results.getFoundIdsCount(), results.getNotFoundValuesCount());
        return results;
    }

    private enum ApiVersion {
        INITIAL_2023(1),
        SECOND_JUNE_2024(2);
        private final int number;
        private ApiVersion(int n) {
            this.number = n;
        }
        public int getNumber() { return number; }
        public static ApiVersion valueOf(int vi) {
            for (ApiVersion v : ApiVersion.values()) {
                if (v.getNumber() == vi) return v;
            }
            throw new IllegalArgumentException("API version value not valid");
        }
    }
    private static Integer DEFAULT_API_VERSION = 2;
    private ApiVersion checkApiVersion(CuppingSessionDto cuppingSession) {
        if (cuppingSession.getApiVersion() == null) {
            cuppingSession.setApiVersion(DEFAULT_API_VERSION);
        }
        
        ApiVersion version = ApiVersion.valueOf(cuppingSession.getApiVersion());
        
        switch(version) {
            case INITIAL_2023 -> {
                for (AssessmentDto assessment : cuppingSession.getAssessments()) {
                    if (assessment.getExtrinsicSection() != null) {
                        assessment.getExtrinsicSection().setCertifications(null);
                        assessment.getExtrinsicSection().setFarmingInfo(null);
                        assessment.getExtrinsicSection().setProcessingInfo(null);
                        assessment.getExtrinsicSection().setTradingInfo(null);
                    }
                }
            }
            case SECOND_JUNE_2024 -> {
                for (AssessmentDto assessment : cuppingSession.getAssessments()) {
                    if (assessment.getExtrinsicSection() != null) {
                        assessment.getExtrinsicSection().setCoffeeLot(null);
                        assessment.getExtrinsicSection().setFarm(null);
                        assessment.getExtrinsicSection().setOrigin(null);
                    }
                }
            }
            default -> throw new IllegalArgumentException(version + " is not a valid version");
        }
        return version;
    }
}
