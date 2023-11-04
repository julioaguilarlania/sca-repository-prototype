package coffee.sca.repository.rest;

import coffee.sca.repository.daos.UserAccessDao;
import coffee.sca.repository.dtos.AccessToken;
import coffee.sca.repository.dtos.AuthRequestDto;
import coffee.sca.repository.dtos.RegistrationRequestDto;
import coffee.sca.repository.dtos.UserDto;
import coffee.sca.repository.dtos.UserWithAccessKeyDto;
import coffee.sca.repository.entities.Role;
import coffee.sca.repository.entities.UserAccess;
import coffee.sca.repository.services.UserAccessService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.security.SecuritySchemes;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.modelmapper.Converter;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeMap;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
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
    
    UserAccessService userService;
    UserAccessDao userDao;
    ModelMapper mapper;

    public UserController(UserAccessService userService, UserAccessDao userDao, ModelMapper mapper) {
        this.userService = userService;
        this.userDao = userDao;
        this.mapper = mapper;
    }
    
    private Converter<UUID, String> uuidToString = u -> u.toString();
    @PostConstruct
    private void prepareMapper() {
        TypeMap<UserAccess, UserDto> dtoMapper = this.mapper.createTypeMap(UserAccess.class, UserDto.class);
        dtoMapper.addMapping(UserAccess::getUidUser, UserDto::setId);
        /*
        propMapper.addMappings(
                mpr -> mpr.using(uuidToString).map(UserAccess::getUidUser,UserDto::setId)
        );
*/
    }
    
    
    @GetMapping(value="/users", params = {"name"})
    @Operation(
            description = "Get list of users whose name or email matches the value"
    )
    //@SecurityRequirement(name = "AccessToken")
    public ResponseEntity<List<UserDto>> getUsers(
            @RequestParam 
            @Parameter(name = "name", description = "String to be found in name or email")
                    String name, HttpServletRequest request) {
        if (checkRole(request, "ADMIN")) {
            List<UserDto> users = this.userDao
                    .findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(name, name)
                    .stream()
                    .map(this::toDto)
                    .toList();
            return ResponseEntity.ok(users);
        }
        else {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .header("ERROR", "Operation not available for current user")
                    .build();
        }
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
    
    @PostMapping(value="/users/{id}/access_key")
    @Operation(
            description = "Sets a random access key for a user"
    )
    public ResponseEntity<UserWithAccessKeyDto> setAccessKey(
            @PathVariable("id") String id,
            HttpServletRequest request) {
        try {
            UUID currentUid = (UUID) request.getAttribute("USER_UID");
            if (currentUid != null &&
                    (checkRole(request, "ADMIN")) || currentUid.equals(id)) {
                UserAccess user = userService.setRandomAccessKey(id);
                UserWithAccessKeyDto resultUser = mapper.map(user, UserWithAccessKeyDto.class);
                resultUser.setAccessKey(user.getTemp());
                return ResponseEntity.ok(resultUser);
            }
            else {
                return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .header("ERROR", "Operation not available for current user")
                    .build(); 
            }
        }
        catch(Exception ex) {
            return ResponseEntity
                    .status(HttpStatus.UNPROCESSABLE_ENTITY)
                    .header("ERROR", ex.getMessage())
                    .build(); 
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
    
    @PostMapping(value="/users/register")
    @Operation(
            description = "Request registration of new user",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description="User data. See Schemas section for details of the expected attributes.",
                    required = true
            )
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successful operation"),
        @ApiResponse(responseCode = "422", description = "Error: Required information is missing",
                headers = {@Header(name = "Error", description = "Details of the wrong information")})
    })
    @SecurityRequirements()
    public ResponseEntity<UserDto> register(@RequestBody RegistrationRequestDto rr) {
        try {
            UserAccess newUser = userService.registerUser(toEntity(rr));
            return ResponseEntity
                    .ok()
                    .header("USER_UID", newUser.getUidUser().toString())
                    .body(toDto(newUser));
        }
        catch(Exception ex) {
            return ResponseEntity
                    .status(HttpStatus.UNPROCESSABLE_ENTITY)
                    .header("ERROR", ex.getMessage())
                    .build();
        }
    }
    
    @PostMapping(value = "/auth/request_token")
    @Operation(
            description = "Request access token",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description="User data. Only email and access_key are required",
                    required = true
            )
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode="200", description="Successful operation"),
        @ApiResponse(responseCode="422", description="Error: Missing or incorrect information",
                headers = {@Header(name = "Error", description = "Details of the wrong information")})
    })
    @SecurityRequirements()
    public ResponseEntity<AccessToken> requestAccessToken(@RequestBody AuthRequestDto request) {
        try {
            return ResponseEntity.ok(userService.createAccessToken(request));
        }
        catch (Exception ex) {
            return ResponseEntity
                    .status(HttpStatus.UNPROCESSABLE_ENTITY)
                    .header("ERROR", ex.getMessage())
                    .build();
        }
    }
    
    @PostMapping(value = "/auth/refresh_token")
    @Operation(
            description = "Refresh access token",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description="Access token to be extended. It must not have expired.",
                    required = true
            )
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode="200", description="Successful operation"),
        @ApiResponse(responseCode="422", description="Error: Incorrect or expired token",
                headers = {@Header(name = "Error", description = "Details of the error")})
    })
    public ResponseEntity<AccessToken> refreshAccessToken(@RequestBody AccessToken token) {
        return ResponseEntity.ok(null);
    }
    
        
    private boolean checkRole(HttpServletRequest request, String role) {
        String foundRole = (String) request.getAttribute("ROLE");
        if (StringUtils.hasText(role) && role.equals(foundRole)) {
            return true;
        }
        else {
            return false;
        }
    }
    
    
    private UserDto toDto(UserAccess user) {
        return mapper.map(user, UserDto.class);
    }
    
    private UserAccess toEntity(UserDto userDto) {
        UserAccess ua = mapper.map(userDto, UserAccess.class);
        ua.setRoleName(new Role());
        ua.getRoleName().setName(userDto.getRole());
        return ua;
    }
    
    private UserAccess toEntity(RegistrationRequestDto reqDto) {
        return toEntity(mapper.map(reqDto, UserDto.class));
    }
}
