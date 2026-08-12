package com.townrise.centralservices.security;

import io.jsonwebtoken.JwtException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JwtUtilTest {

    private JwtUtil jwtUtil;

    @BeforeEach
    void setUp() {
        String secret = "test-secret-key-that-is-at-least-64-characters-long-to-satisfy-hs512-requirements-for-jwt-signing";
        long expiration = 3600000L;
        jwtUtil = new JwtUtil(secret, expiration);
    }

    @Test
    void testGenerateToken() {
        String username = "testuser";
        List<String> roles = Arrays.asList("ROLE_USER", "ROLE_ADMIN");
        String system = "WHEEL_HUB";

        String token = jwtUtil.generateToken(username, roles, system);

        assertNotNull(token);
        assertFalse(token.isEmpty());
    }

    @Test
    void testGenerateTokenWithUserDetails() {
        String username = "testuser";
        List<String> roles = Arrays.asList("ROLE_USER");
        String system = "MARKETPLACE";
        String userId = "user123";
        String email = "test@example.com";

        String token = jwtUtil.generateToken(username, roles, system, userId, email);

        assertNotNull(token);
        assertEquals(username, jwtUtil.extractUsername(token));
        assertEquals(userId, jwtUtil.extractUserId(token).orElse(null));
        assertEquals(email, jwtUtil.extractEmail(token).orElse(null));
        assertEquals(system, jwtUtil.extractSystem(token).orElse(null));
    }

    @Test
    void testExtractUsername() {
        String username = "testuser";
        String token = jwtUtil.generateToken(username, Arrays.asList("ROLE_USER"), "WHEEL_HUB");

        String extractedUsername = jwtUtil.extractUsername(token);

        assertEquals(username, extractedUsername);
    }

    @Test
    void testExtractRoles() {
        List<String> roles = Arrays.asList("ROLE_USER", "ROLE_ADMIN");
        String token = jwtUtil.generateToken("testuser", roles, "WHEEL_HUB");

        List<String> extractedRoles = jwtUtil.extractRoles(token);

        assertEquals(2, extractedRoles.size());
        assertTrue(extractedRoles.contains("ROLE_USER"));
        assertTrue(extractedRoles.contains("ROLE_ADMIN"));
    }

    @Test
    void testExtractSystem() {
        String system = "MARKETPLACE";
        String token = jwtUtil.generateToken("testuser", Arrays.asList("ROLE_USER"), system);

        String extractedSystem = jwtUtil.extractSystem(token).orElse(null);

        assertEquals(system, extractedSystem);
    }

    @Test
    void testIsTokenValid() {
        String token = jwtUtil.generateToken("testuser", Arrays.asList("ROLE_USER"), "WHEEL_HUB");

        assertTrue(jwtUtil.isTokenValid(token));
    }

    @Test
    void testIsTokenInvalid() {
        String invalidToken = "invalid.token.here";

        assertFalse(jwtUtil.isTokenValid(invalidToken));
    }

    @Test
    void testIsTokenNotExpired() {
        String token = jwtUtil.generateToken("testuser", Arrays.asList("ROLE_USER"), "WHEEL_HUB");

        assertFalse(jwtUtil.isTokenExpired(token));
    }

    @Test
    void testGetExpirationDate() {
        String token = jwtUtil.generateToken("testuser", Arrays.asList("ROLE_USER"), "WHEEL_HUB");

        assertTrue(jwtUtil.getExpirationDate(token).isPresent());
        assertNotNull(jwtUtil.getExpirationDate(token).get());
    }
}
