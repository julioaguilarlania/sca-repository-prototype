package coffee.sca.repository.rest;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;
import java.util.stream.Stream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.stubbing.Answer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;

import coffee.sca.repository.spring.AuthenticationInterceptor;
import jakarta.servlet.http.HttpServletRequest;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("rest-test")
public class CuppingSessionControllerTest {

    private static final Logger LOGGER = LoggerFactory.getLogger(CuppingSessionControllerTest.class);

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @MockBean
    private AuthenticationInterceptor authenticationInterceptor;

    private String baseUrl;

    @BeforeEach
    public void setUp() throws Exception {
        baseUrl = "http://localhost:" + port;

        when(authenticationInterceptor.preHandle(any(), any(), any())).thenAnswer(new Answer<Boolean>() {
            @Override
            public Boolean answer(InvocationOnMock invocation) throws Throwable {
                HttpServletRequest request = invocation.getArgument(0);
                request.setAttribute(AuthenticationInterceptor.UID_ATTRIBUTE, UUID.randomUUID());
                request.setAttribute(AuthenticationInterceptor.APP_ATTRIBUTE, "test-app");
                return true;
            }
        });
    }

    @Test
    public void testCuppingSessionEndpointWithAllJsonFiles() throws IOException {
        try (Stream<Path> paths = Files.walk(Paths.get("rest-tests"))) {
            paths
                    .filter(Files::isRegularFile)
                    .filter(path -> path.toString().endsWith(".json"))
                    .forEach(this::testJsonFile);
        }
    }

    private void testJsonFile(Path path) {
        try {
            String jsonContent = new String(Files.readAllBytes(path));
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<String> request = new HttpEntity<>(jsonContent, headers);

            ResponseEntity<String> response = restTemplate.postForEntity(baseUrl + "/api/cupping_session", request,
                    String.class);

            LOGGER.info("Testing file: " + path.getFileName().toString() + " - Status: " + response.getStatusCode());

            assertTrue(
                    response.getStatusCode() == HttpStatus.OK || response.getStatusCode() == HttpStatus.UNPROCESSABLE_ENTITY,
                    "Unexpected status code for file " + path.getFileName().toString() + ": " + response.getStatusCode());

        } catch (IOException e) {
            throw new RuntimeException("Failed to read file " + path.toString(), e);
        }
    }
}
