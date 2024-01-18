package coffee.sca.repository.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

/**
 *
 * @author Jaguilar
 */
@Entity
public class VSessionsCount {
    @Id
    private String providerName;
    private Long sessionsCount;

    public String getProviderName() {
        return providerName;
    }

    public void setProviderName(String providerName) {
        this.providerName = providerName;
    }

    public Long getSessionsCount() {
        return sessionsCount;
    }

    public void setSessionsCount(Long sessionsCount) {
        this.sessionsCount = sessionsCount;
    }
    
}
