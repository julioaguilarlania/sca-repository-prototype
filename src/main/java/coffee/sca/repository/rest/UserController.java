package coffee.sca.repository.rest;

import coffee.sca.repository.daos.UserAccessDao;
import coffee.sca.repository.dtos.AccessToken;
import coffee.sca.repository.dtos.UserDto;
import coffee.sca.repository.entities.UserAccess;
import io.swagger.v3.oas.annotations.Operation;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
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
    
    @GetMapping(value="/users/{id}")
    @Operation(
        description = "Get a user information by the id assigned at registration"
    )
    public ResponseEntity<UserDto> getUserById(@PathVariable("id") String id) {
        Optional<UserAccess> userOp = this.userDao
                .findById(UUID.fromString(id));
        if (userOp.isPresent()) {
            return ResponseEntity.ok(toDto(userOp.get()));
        }
        else {
            return ResponseEntity.notFound().build();
        }
        
    }
    
    @GetMapping(value="/requests")
    @Operation(
            description = "Get list of registration requests"
    )
    public List<UserDto> getRequests() {
        return this.userDao
                .findByStatus("REQUESTED")
                .stream()
                .map(this::toDto)
                .toList();
    }
    
    @PostMapping(value="/auth/register")
    @Operation(
            description = "Request registration of new user",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description="User data. See Schemas section for details of the expected attributes.",
                    required = true
            )
    )
    public ResponseEntity<UserDto> register(@RequestBody UserDto user) {
        return ResponseEntity.ok(null);
    }
    
    @PostMapping(value = "/auth/request_token")
    @Operation(
            description = "Request access token",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description="User data. Only email and access_key are required",
                    required = true
            )
    )
    public ResponseEntity<AccessToken> requestAccessToken(@RequestBody UserDto user) {
        return ResponseEntity.ok(null);
    }
    
    @PostMapping(value = "/auth/refresh_token")
    @Operation(
            description = "Refresh access token",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description="Access token to be extended. It must not have expired.",
                    required = true
            )
    )
    public ResponseEntity<AccessToken> refreshAccessToken(@RequestBody AccessToken token) {
        return ResponseEntity.ok(null);
    }
    private UserDto toDto(UserAccess user) {
        return mapper.map(user, UserDto.class);
    }
    
    private UserAccess toEntity(UserDto userDto) {
        return mapper.map(userDto, UserAccess.class);
    }
}
