package coffee.sca.repository.rest;

import coffee.sca.repository.daos.UserAccessDao;
import coffee.sca.repository.dtos.UserDto;
import coffee.sca.repository.entities.UserAccess;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author JulioAguilar
 */
@RestController("/api")
public class UserController {
    
    UserAccessDao userDao;

    public UserController(UserAccessDao userDao) {
        this.userDao = userDao;
    }  
    
    
    @GetMapping(value="/users", params = {"name"})
    public List<UserDto> getUsers(@RequestParam String name) {
        return this.userDao
                .findByNameContainingIgnoreCase(name)
                .stream()
                .map(this::toDto)
                .toList();
    }
    
    private UserDto toDto(UserAccess user) {
        return new UserDto();
    }
}
