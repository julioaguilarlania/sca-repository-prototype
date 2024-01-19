package coffee.sca.repository.services;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jaguilar
 */
public class CataSearchResults {
    
    private List<Integer> foundIds;
    private List<String> notFoundValues;

    public List<Integer> getFoundIds() {
        return foundIds;
    }

    public void setFoundIds(List<Integer> foundIds) {
        this.foundIds = foundIds;
    }
    
    public void addFoundId(Integer id) {
        if (foundIds == null) {
            foundIds = new ArrayList<>();
        }
        foundIds.add(id);
    }
    
    public int getFoundIdsCount() {
        return foundIds == null ? 0 : foundIds.size();
    }

    public List<String> getNotFoundValues() {
        return notFoundValues;
    }

    public void setNotFoundValues(List<String> notFoundValues) {
        this.notFoundValues = notFoundValues;
    }

    public void addNotFoundValue(String section, String value) {
        if (notFoundValues == null) {
            notFoundValues = new ArrayList<>();
        }
        notFoundValues.add(section + ":" + value);
    }

    public int getNotFoundValuesCount() {
        return notFoundValues == null ? 0 : notFoundValues.size();
    }
}
