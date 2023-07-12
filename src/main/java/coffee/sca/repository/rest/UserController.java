package coffee.sca.repository.rest;

import coffee.sca.repository.daos.UserAccessDao;
import coffee.sca.repository.dtos.UserDto;
import coffee.sca.repository.entities.UserAccess;
import java.util.List;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author JulioAguilar
 */
@RestController
@RequestMapping("/api")
public class UserController {
    
    UserAccessDao userDao;
    ModelMapper mapper;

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
        return mapper.map(user, UserDto.class);
    }
    
    private UserAccess toEntity(UserDto userDto) {
        return mapper.map(userDto, UserAccess.class);
    }
}
