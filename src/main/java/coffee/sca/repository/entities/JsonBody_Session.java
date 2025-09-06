package coffee.sca.repository.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;

/**
 *
 * @author Jaguilar
 */
@Entity
@Table(name = "json_body_session")
public class JsonBody_Session {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "body")
    private String body;
    
    @Column(name = "uid_session")
    private String uidSession;

    public JsonBody_Session() {
    }

    public JsonBody_Session(String body) {
        this.body = body;
    }
    

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public String getUidSession() {
        return uidSession;
    }

    public void setUidSession(String uidSession) {
        this.uidSession = uidSession;
    }
    
    
}
