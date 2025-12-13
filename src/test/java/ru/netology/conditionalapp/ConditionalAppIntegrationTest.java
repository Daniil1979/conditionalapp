package ru.netology.conditionalapp;

import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Testcontainers
public class ConditionalAppIntegrationTest {

    @Container
    private static final GenericContainer<?> devContainer = new GenericContainer<>("devapp:latest")
            .withExposedPorts(8080);

    @Container
    private static final GenericContainer<?> prodContainer = new GenericContainer<>("prodapp:latest")
            .withExposedPorts(8081);

    private static final RestTemplate restTemplate = new RestTemplate();

    @Test
    void shouldReturnDevProfile() {
        String url = "http://localhost:" + devContainer.getMappedPort(8080) + "/profile";
        ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
        assertEquals("Current profile is dev", response.getBody());
    }

    @Test
    void shouldReturnProdProfile() {
        String url = "http://localhost:" + prodContainer.getMappedPort(8081) + "/profile";
        ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
        assertEquals("Current profile is production", response.getBody());
    }
}