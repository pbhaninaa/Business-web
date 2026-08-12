package com.townrise.centralservices.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.townrise.centralservices.dto.AuthenticationRequest;
import com.townrise.centralservices.dto.TokenValidationRequest;
import com.townrise.centralservices.security.JwtUtil;
import com.townrise.centralservices.services.AuthenticationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class AuthenticationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private AuthenticationService authenticationService;

    @MockBean
    private JwtUtil jwtUtil;

    @Test
    void testGenerateToken_Success() throws Exception {
        AuthenticationRequest request = new AuthenticationRequest();
        request.setSystemName("WHEEL_HUB");
        request.setUsername("testuser");
        request.setUserId("user123");
        request.setEmail("test@example.com");
        request.setRoles(Arrays.asList("ROLE_USER"));

        String expectedToken = "test.jwt.token";

        when(authenticationService.generateToken(anyString(), anyString(), anyString(), anyString(), anyList(), anyString(), anyString()))
                .thenReturn(expectedToken);

        mockMvc.perform(post("/api/auth/generate-token")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.token").value(expectedToken))
                .andExpect(jsonPath("$.data.username").value("testuser"));
    }

    @Test
    void testValidateToken_Valid() throws Exception {
        TokenValidationRequest request = new TokenValidationRequest();
        request.setSystemName("MARKETPLACE");
        request.setToken("valid.jwt.token");

        when(authenticationService.validateToken(anyString(), anyString(), anyString(), anyString()))
                .thenReturn(true);
        when(jwtUtil.extractUsername(anyString())).thenReturn("testuser");
        when(jwtUtil.extractUserId(anyString())).thenReturn(Optional.of("user123"));
        when(jwtUtil.extractEmail(anyString())).thenReturn(Optional.of("test@example.com"));
        when(jwtUtil.extractRoles(anyString())).thenReturn(Arrays.asList("ROLE_USER"));
        when(jwtUtil.extractSystem(anyString())).thenReturn(Optional.of("MARKETPLACE"));

        mockMvc.perform(post("/api/auth/validate-token")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.valid").value(true))
                .andExpect(jsonPath("$.data.username").value("testuser"));
    }

    @Test
    void testValidateToken_Invalid() throws Exception {
        TokenValidationRequest request = new TokenValidationRequest();
        request.setSystemName("WHEEL_HUB");
        request.setToken("invalid.jwt.token");

        when(authenticationService.validateToken(anyString(), anyString(), anyString(), anyString()))
                .thenReturn(false);

        mockMvc.perform(post("/api/auth/validate-token")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.valid").value(false));
    }

    @Test
    void testHealthCheck() throws Exception {
        mockMvc.perform(get("/api/auth/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data").value("Authentication service is running"));
    }
}
