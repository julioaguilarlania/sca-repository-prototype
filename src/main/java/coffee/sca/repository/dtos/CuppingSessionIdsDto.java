package coffee.sca.repository.dtos;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 *
 * @author jaguilar
 */

class AssignedId {
    private String id;
    private String uid;

    public AssignedId(String id, String uid) {
        this.id = id;
        this.uid = uid;
    }

    
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }
    
    
}

public class CuppingSessionIdsDto {
    private String uid;
    private List<AssignedId> cuppers;
    private List<AssignedId> samples;

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public List<AssignedId> getCuppers() {
        return cuppers;
    }

    public void setCuppers(List<AssignedId> cuppers) {
        this.cuppers = cuppers;
    }

    public List<AssignedId> getSamples() {
        return samples;
    }

    public void setSamples(List<AssignedId> samples) {
        this.samples = samples;
    }
    
    public void addCupper(String id, String uid) {
        if (cuppers == null) {
            cuppers = new ArrayList<>();
        }
        cuppers.add(new AssignedId(id, uid));
    }
    
    public void addSample(String id, String uid) {
        if (samples == null) {
            samples = new ArrayList<>();
        }
        samples.add(new AssignedId(id, uid));
    }
    
}
