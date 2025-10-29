package com.hz.restaurantmanagement.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hz.restaurantmanagement.dto.UserCreateDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class UserControllerIntegrationTest {

    @LocalServerPort int port;
    @Autowired TestRestTemplate restTemplate;
    @Autowired ObjectMapper objectMapper;

    @Test
    void createAndGetUser() throws Exception {
        String base = "http://localhost:" + port + "/api/v1";

        UserCreateDTO dto = new UserCreateDTO();
        dto.setName("ITTest");
        dto.setEmail("it@example.com");
        dto.setLogin("ittest");
        dto.setPassword("Senha123!");
        dto.setUserType("CLIENTE");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> req = new HttpEntity<>(objectMapper.writeValueAsString(dto), headers);

        ResponseEntity<String> resp = restTemplate.postForEntity(base + "/users", req, String.class);
        assertEquals(HttpStatus.CREATED, resp.getStatusCode());
    }
}
