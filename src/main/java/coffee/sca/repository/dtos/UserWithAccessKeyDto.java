package coffee.sca.repository.dtos;

/**
 *
 * @author jaguilar
 */
public class UserWithAccessKeyDto extends UserDto {
    
    private String accessKey;

    public String getAccessKey() {
        return accessKey;
    }

    public void setAccessKey(String accessKey) {
        this.accessKey = accessKey;
    }
}
