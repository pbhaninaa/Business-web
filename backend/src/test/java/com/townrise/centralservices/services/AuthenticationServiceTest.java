package com.townrise.centralservices.services;

import com.townrise.centralservices.entities.AuthenticationLog;
import com.townrise.centralservices.repositories.AuthenticationLogRepository;
import com.townrise.centralservices.security.JwtUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthenticationServiceTest {

    @Mock
    private JwtUtil jwtUtil;

    @Mock
    private AuthenticationLogRepository authLogRepository;

    @Mock
    private AuditLogService auditLogService;

    @InjectMocks
    private AuthenticationService authenticationService;

    private String testSystemName = "WHEEL_HUB";
    private String testUsername = "testuser";
    private String testUserId = "user123";
    private String testEmail = "test@example.com";
    private List<String> testRoles = Arrays.asList("ROLE_USER");
    private String testIpAddress = "127.0.0.1";
    private String testUserAgent = "Mozilla/5.0";

    @BeforeEach
    void setUp() {
        // Setup mocks
        when(authLogRepository.save(any(AuthenticationLog.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
    }

    @Test
    void testGenerateToken_Success() {
        String expectedToken = "test.jwt.token";
        when(jwtUtil.generateToken(anyString(), anyList(), anyString(), anyString(), anyString()))
                .thenReturn(expectedToken);

        String token = authenticationService.generateToken(
                testSystemName, testUsername, testUserId, testEmail, testRoles, testIpAddress, testUserAgent
        );

        assertNotNull(token);
        assertEquals(expectedToken, token);
        verify(authLogRepository, times(1)).save(any(AuthenticationLog.class));
        verify(auditLogService, times(1)).logAction(anyString(), anyString(), anyString(), anyString(), any());
    }

    @Test
    void testValidateToken_Success() {
        String testToken = "valid.jwt.token";
        when(jwtUtil.isTokenValid(testToken)).thenReturn(true);
        when(jwtUtil.extractUsername(testToken)).thenReturn(testUsername);

        boolean isValid = authenticationService.validateToken(
                testSystemName, testToken, testIpAddress, testUserAgent
        );

        assertTrue(isValid);
        verify(authLogRepository, times(1)).save(any(AuthenticationLog.class));
    }

    @Test
    void testValidateToken_Invalid() {
        String testToken = "invalid.jwt.token";
        when(jwtUtil.isTokenValid(testToken)).thenReturn(false);

        boolean isValid = authenticationService.validateToken(
                testSystemName, testToken, testIpAddress, testUserAgent
        );

        assertFalse(isValid);
        verify(authLogRepository, times(1)).save(any(AuthenticationLog.class));
    }

    @Test
    void testLogLogin_Success() {
        authenticationService.logLogin(
                testSystemName, testUsername, testEmail, true, testIpAddress, testUserAgent, null
        );

        verify(authLogRepository, times(1)).save(any(AuthenticationLog.class));
        verify(auditLogService, times(1)).logAction(anyString(), anyString(), anyString(), anyString(), any());
    }

    @Test
    void testLogLogin_Failure() {
        String failureReason = "INVALID_CREDENTIALS";

        authenticationService.logLogin(
                testSystemName, testUsername, testEmail, false, testIpAddress, testUserAgent, failureReason
        );

        verify(authLogRepository, times(1)).save(any(AuthenticationLog.class));
        verify(auditLogService, times(1)).logAction(anyString(), anyString(), anyString(), anyString(), any());
    }

    @Test
    void testLogLogout() {
        authenticationService.logLogout(testSystemName, testUsername, testIpAddress, testUserAgent);

        verify(authLogRepository, times(1)).save(any(AuthenticationLog.class));
        verify(auditLogService, times(1)).logAction(anyString(), anyString(), anyString(), anyString(), any());
    }
}
