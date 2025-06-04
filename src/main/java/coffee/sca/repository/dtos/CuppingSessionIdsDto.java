package coffee.sca.repository.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author jaguilar
 */
@Schema(
        name = "Assigned Id",
        type = "object",
        description = "Original Id as uploaded and assigned UUID"
)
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

@Schema(
        name = "Cupping Session Ids",
        type = "object",
        description = "Ids assigned to the main elements of a cupping session"
)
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
    
    public void addCupper(String id, String uid) {
        if (cuppers == null) {
            cuppers = new ArrayList<>();
        }
        cuppers.add(new AssignedId(id, uid));
    }

    public List<AssignedId> getSamples() {
        return samples;
    }

    public void setSamples(List<AssignedId> samples) {
        this.samples = samples;
    }
    
    public void addSample(String id, String uid) {
        if (samples == null) {
            samples = new ArrayList<>();
        }
        samples.add(new AssignedId(id, uid));
    }
    
}
