package coffee.sca.repository.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author jaguilar
 */
public class OperationResult<T extends Object> {
    List<String> warnings;
    T result;

    public List<String> getWarnings() {
        return warnings;
    }

    public void setWarnings(List<String> warnings) {
        this.warnings = warnings;
    }

    public T getResult() {
        return result;
    }

    public void setResult(T result) {
        this.result = result;
    }
    
    public void addWarning(String warn) {
        if (warnings == null) {
            warnings = new ArrayList<>();
        }
        warnings.add(warn);
    }
    
    
    
}
