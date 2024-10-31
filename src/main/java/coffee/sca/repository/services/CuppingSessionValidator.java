package coffee.sca.repository.services;

import coffee.sca.repository.dtos.CuppingSessionDto;


/**
 *
 * @author Jaguilar
 */
public class CuppingSessionValidator {

    public static CuppingSessionDto validate(CuppingSessionDto session) {
        try {
            CuppingSessionDto validData = (CuppingSessionDto) session.clone();
            return validData;
        }
        catch(CloneNotSupportedException cnse) {
            return null;
        }
    }
}
