package coffee.sca.repository.dtos;

import java.util.Collection;
import java.util.Date;

/**
 *
 * @author jaguilar
 */
public class CoffeeSampleDto {
    private String id;
    private Date sampleDate;
    private String sampleNumber;
    private String sampleIdentifier;
    private String sampleWeight;
    private String sampleType;
    private String sampleDescription;
    private String producerName;
    private String producerInfo;
    private Object extendedInformation;
    private String varieties;
    private FarmDto farm;
    private String origin;
    private CoffeeLotDto lot;
    //TODO: MAP
    //private Collection<CoffeeProcessing> coffeeProcessingCollection;
}
