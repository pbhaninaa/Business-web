package com.townrise.centralservices.services;

import com.townrise.centralservices.entities.User;
import com.townrise.centralservices.repositories.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private AuditLogService auditLogService;

    @InjectMocks
    private UserService userService;

    private User testUser;

    @BeforeEach
    void setUp() {
        testUser = User.builder()
                .id(1L)
                .username("testuser")
                .email("test@example.com")
                .passwordHash("$2a$10$hashedpassword")
                .firstName("Test")
                .lastName("User")
                .phoneNumber("+1234567890")
                .systemName("WHEEL_HUB")
                .status("ACTIVE")
                .emailVerified(false)
                .phoneVerified(false)
                .failedLoginAttempts(0)
                .build();
        testUser.addRole("USER");
    }

    @Test
    void testCreateUser_Success() {
        // Given
        when(userRepository.findByUsername(anyString())).thenReturn(Optional.empty());
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.empty());
        when(userRepository.save(any(User.class))).thenReturn(testUser);

        // When
        User result = userService.createUser(
                "WHEEL_HUB",
                "testuser",
                "test@example.com",
                "Password123!",
                "Test",
                "User",
                "+1234567890",
                Arrays.asList("USER")
        );

        // Then
        assertNotNull(result);
        assertEquals("testuser", result.getUsername());
        assertEquals("test@example.com", result.getEmail());
        verify(userRepository).save(any(User.class));
        verify(auditLogService).logAction(anyString(), anyString(), anyString(), anyString(), anyString());
    }

    @Test
    void testCreateUser_UsernameAlreadyExists() {
        // Given
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(testUser));

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                userService.createUser(
                        "WHEEL_HUB",
                        "testuser",
                        "newemail@example.com",
                        "Password123!",
                        "Test",
                        "User",
                        "+1234567890",
                        Arrays.asList("USER")
                )
        );

        assertEquals("Username already exists", exception.getMessage());
        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void testCreateUser_EmailAlreadyExists() {
        // Given
        when(userRepository.findByUsername(anyString())).thenReturn(Optional.empty());
        when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.of(testUser));

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                userService.createUser(
                        "WHEEL_HUB",
                        "newusername",
                        "test@example.com",
                        "Password123!",
                        "Test",
                        "User",
                        "+1234567890",
                        Arrays.asList("USER")
                )
        );

        assertEquals("Email already exists", exception.getMessage());
        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void testGetUserById_Success() {
        // Given
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));

        // When
        Optional<User> result = userService.getUserById(1L);

        // Then
        assertTrue(result.isPresent());
        assertEquals("testuser", result.get().getUsername());
        verify(userRepository).findById(1L);
    }

    @Test
    void testGetUserByUsername_Success() {
        // Given
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(testUser));

        // When
        Optional<User> result = userService.getUserByUsername("testuser");

        // Then
        assertTrue(result.isPresent());
        assertEquals("testuser", result.get().getUsername());
        verify(userRepository).findByUsername("testuser");
    }

    @Test
    void testGetUserByEmail_Success() {
        // Given
        when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.of(testUser));

        // When
        Optional<User> result = userService.getUserByEmail("test@example.com");

        // Then
        assertTrue(result.isPresent());
        assertEquals("test@example.com", result.get().getEmail());
        verify(userRepository).findByEmail("test@example.com");
    }

    @Test
    void testGetUsersBySystem_Success() {
        // Given
        List<User> users = Arrays.asList(testUser);
        when(userRepository.findBySystemName("WHEEL_HUB")).thenReturn(users);

        // When
        List<User> result = userService.getUsersBySystem("WHEEL_HUB");

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("testuser", result.get(0).getUsername());
        verify(userRepository).findBySystemName("WHEEL_HUB");
    }

    @Test
    void testUpdateUser_Success() {
        // Given
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(userRepository.save(any(User.class))).thenReturn(testUser);

        // When
        User result = userService.updateUser(1L, "Updated", "Name", "+9876543210", null, "WHEEL_HUB");

        // Then
        assertNotNull(result);
        assertEquals("Updated", result.getFirstName());
        assertEquals("Name", result.getLastName());
        verify(userRepository).save(any(User.class));
    }

    @Test
    void testLockUser_Success() {
        // Given
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(userRepository.save(any(User.class))).thenReturn(testUser);

        // When
        userService.lockUser(1L, null, "WHEEL_HUB", "admin");

        // Then
        verify(userRepository).save(any(User.class));
        verify(auditLogService).logAction(anyString(), eq("USER_LOCKED"), anyString(), anyString(), anyString());
    }

    @Test
    void testUnlockUser_Success() {
        // Given
        testUser.setStatus("LOCKED");
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(userRepository.save(any(User.class))).thenReturn(testUser);

        // When
        userService.unlockUser(1L, "WHEEL_HUB", "admin");

        // Then
        verify(userRepository).save(any(User.class));
        verify(auditLogService).logAction(anyString(), eq("USER_UNLOCKED"), anyString(), anyString(), anyString());
    }

    @Test
    void testAddRole_Success() {
        // Given
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(userRepository.save(any(User.class))).thenReturn(testUser);

        // When
        userService.addRole(1L, "ADMIN", "WHEEL_HUB", "admin");

        // Then
        verify(userRepository).save(any(User.class));
        verify(auditLogService).logAction(anyString(), eq("ROLE_ADDED"), anyString(), anyString(), anyString());
    }

    @Test
    void testRemoveRole_Success() {
        // Given
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(userRepository.save(any(User.class))).thenReturn(testUser);

        // When
        userService.removeRole(1L, "USER", "WHEEL_HUB", "admin");

        // Then
        verify(userRepository).save(any(User.class));
        verify(auditLogService).logAction(anyString(), eq("ROLE_REMOVED"), anyString(), anyString(), anyString());
    }

    @Test
    void testVerifyEmail_Success() {
        // Given
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(userRepository.save(any(User.class))).thenReturn(testUser);

        // When
        userService.verifyEmail(1L, "WHEEL_HUB");

        // Then
        verify(userRepository).save(any(User.class));
        verify(auditLogService).logAction(anyString(), eq("EMAIL_VERIFIED"), anyString(), anyString(), anyString());
    }

    @Test
    void testVerifyPhone_Success() {
        // Given
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(userRepository.save(any(User.class))).thenReturn(testUser);

        // When
        userService.verifyPhone(1L, "WHEEL_HUB");

        // Then
        verify(userRepository).save(any(User.class));
        verify(auditLogService).logAction(anyString(), eq("PHONE_VERIFIED"), anyString(), anyString(), anyString());
    }

    @Test
    void testIsPasswordStrong_Valid() {
        // Valid password with all requirements
        assertTrue(userService.isPasswordStrong("Password123!"));
    }

    @Test
    void testIsPasswordStrong_TooShort() {
        // Password too short (less than 8 characters)
        assertFalse(userService.isPasswordStrong("Pass1!"));
    }

    @Test
    void testIsPasswordStrong_NoUppercase() {
        // Password without uppercase letter
        assertFalse(userService.isPasswordStrong("password123!"));
    }

    @Test
    void testIsPasswordStrong_NoLowercase() {
        // Password without lowercase letter
        assertFalse(userService.isPasswordStrong("PASSWORD123!"));
    }

    @Test
    void testIsPasswordStrong_NoDigit() {
        // Password without digit
        assertFalse(userService.isPasswordStrong("Password!"));
    }

    @Test
    void testIsPasswordStrong_NoSpecialChar() {
        // Password without special character
        assertFalse(userService.isPasswordStrong("Password123"));
    }

    @Test
    void testIncrementFailedLoginAttempts_AutoLock() {
        // Given
        testUser.setFailedLoginAttempts(4); // Next attempt will be 5th
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(userRepository.save(any(User.class))).thenReturn(testUser);

        // When
        userService.incrementFailedLoginAttempts(1L, "WHEEL_HUB");

        // Then
        verify(userRepository).save(any(User.class));
        verify(auditLogService).logAction(anyString(), eq("USER_AUTO_LOCKED"), anyString(), anyString(), anyString());
    }

    @Test
    void testDeleteUser_Success() {
        // Given
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(userRepository.save(any(User.class))).thenReturn(testUser);

        // When
        userService.deleteUser(1L, "WHEEL_HUB", "admin");

        // Then
        verify(userRepository).save(any(User.class));
        verify(auditLogService).logAction(anyString(), eq("USER_DELETED"), anyString(), anyString(), anyString());
    }
}
