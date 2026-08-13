package com.townrise.centralservices.services;

import com.townrise.centralservices.entities.User;
import com.townrise.centralservices.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final AuditLogService auditLogService;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    /**
     * Create a new user with hashed password
     */
    @Transactional
    public User createUser(String systemName, String username, String email, String password,
                          String firstName, String lastName, String phoneNumber, List<String> roles) {
        // Check if username or email already exists
        if (userRepository.findByUsername(username).isPresent()) {
            auditLogService.logAction(systemName, "USER_CREATE_FAILED", username,
                    String.format("{\"error\":\"Username already exists\",\"username\":\"%s\"}", username), null);
            throw new IllegalArgumentException("Username already exists");
        }

        if (userRepository.findByEmail(email).isPresent()) {
            auditLogService.logAction(systemName, "USER_CREATE_FAILED", username,
                    String.format("{\"error\":\"Email already exists\",\"email\":\"%s\"}", email), null);
            throw new IllegalArgumentException("Email already exists");
        }

        // Hash password
        String passwordHash = passwordEncoder.encode(password);

        // Build user
        User user = User.builder()
                .username(username)
                .email(email)
                .passwordHash(passwordHash)
                .firstName(firstName)
                .lastName(lastName)
                .phoneNumber(phoneNumber)
                .systemName(systemName)
                .status("ACTIVE")
                .build();

        // Add roles
        if (roles != null && !roles.isEmpty()) {
            roles.forEach(user::addRole);
        } else {
            user.addRole("USER"); // Default role
        }

        User savedUser = userRepository.save(user);

        // Log successful creation
        auditLogService.logAction(systemName, "USER_CREATED", username,
                String.format("{\"userId\":\"%d\",\"email\":\"%s\"}", savedUser.getId(), email),
                UUID.randomUUID().toString());

        return savedUser;
    }

    /**
     * Get user by ID
     */
    public Optional<User> getUserById(Long userId) {
        return userRepository.findById(userId);
    }

    /**
     * Get user by username
     */
    public Optional<User> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    /**
     * Get user by email
     */
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    /**
     * Get all users for a specific system
     */
    public List<User> getUsersBySystem(String systemName) {
        return userRepository.findBySystemName(systemName);
    }

    /**
     * Search users by keyword (username, email, first name, last name)
     */
    public List<User> searchUsers(String systemName, String keyword) {
        return userRepository.searchUsers(systemName, keyword);
    }

    /**
     * Update user information
     */
    @Transactional
    public User updateUser(Long userId, String firstName, String lastName, String phoneNumber,
                          String profileImageUrl, String systemName) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        boolean changed = false;
        StringBuilder changes = new StringBuilder();

        if (firstName != null && !firstName.equals(user.getFirstName())) {
            user.setFirstName(firstName);
            changed = true;
            changes.append("firstName,");
        }

        if (lastName != null && !lastName.equals(user.getLastName())) {
            user.setLastName(lastName);
            changed = true;
            changes.append("lastName,");
        }

        if (phoneNumber != null && !phoneNumber.equals(user.getPhoneNumber())) {
            user.setPhoneNumber(phoneNumber);
            changed = true;
            changes.append("phoneNumber,");
        }

        if (profileImageUrl != null && !profileImageUrl.equals(user.getProfileImageUrl())) {
            user.setProfileImageUrl(profileImageUrl);
            changed = true;
            changes.append("profileImageUrl,");
        }

        if (changed) {
            User updatedUser = userRepository.save(user);
            auditLogService.logAction(systemName, "USER_UPDATED", user.getUsername(),
                    String.format("{\"userId\":\"%d\",\"fields\":\"%s\"}", userId, changes.toString()),
                    UUID.randomUUID().toString());
            return updatedUser;
        }

        return user;
    }

    /**
     * Change user password
     */
    @Transactional
    public void changePassword(Long userId, String oldPassword, String newPassword, String systemName) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        // Verify old password
        if (!passwordEncoder.matches(oldPassword, user.getPasswordHash())) {
            auditLogService.logAction(systemName, "PASSWORD_CHANGE_FAILED", user.getUsername(),
                    String.format("{\"userId\":\"%d\",\"error\":\"Invalid old password\"}", userId), null);
            throw new IllegalArgumentException("Invalid old password");
        }

        // Hash and set new password
        String newPasswordHash = passwordEncoder.encode(newPassword);
        user.setPasswordHash(newPasswordHash);
        user.setFailedLoginAttempts(0); // Reset failed attempts
        userRepository.save(user);

        auditLogService.logAction(systemName, "PASSWORD_CHANGED", user.getUsername(),
                String.format("{\"userId\":\"%d\"}", userId), UUID.randomUUID().toString());
    }

    /**
     * Reset password (admin function - no old password required)
     */
    @Transactional
    public void resetPassword(Long userId, String newPassword, String systemName, String adminUsername) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        String newPasswordHash = passwordEncoder.encode(newPassword);
        user.setPasswordHash(newPasswordHash);
        user.setFailedLoginAttempts(0);
        userRepository.save(user);

        auditLogService.logAction(systemName, "PASSWORD_RESET", adminUsername,
                String.format("{\"userId\":\"%d\",\"targetUser\":\"%s\"}", userId, user.getUsername()),
                UUID.randomUUID().toString());
    }

    /**
     * Lock user account
     */
    @Transactional
    public void lockUser(Long userId, LocalDateTime lockUntil, String systemName, String adminUsername) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        user.setStatus("LOCKED");
        user.setLockedUntil(lockUntil);
        userRepository.save(user);

        auditLogService.logAction(systemName, "USER_LOCKED", adminUsername,
                String.format("{\"userId\":\"%d\",\"targetUser\":\"%s\",\"until\":\"%s\"}",
                        userId, user.getUsername(), lockUntil), UUID.randomUUID().toString());
    }

    /**
     * Unlock user account
     */
    @Transactional
    public void unlockUser(Long userId, String systemName, String adminUsername) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        user.setStatus("ACTIVE");
        user.setLockedUntil(null);
        user.setFailedLoginAttempts(0);
        userRepository.save(user);

        auditLogService.logAction(systemName, "USER_UNLOCKED", adminUsername,
                String.format("{\"userId\":\"%d\",\"targetUser\":\"%s\"}", userId, user.getUsername()),
                UUID.randomUUID().toString());
    }

    /**
     * Suspend user account
     */
    @Transactional
    public void suspendUser(Long userId, String systemName, String adminUsername) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        user.setStatus("SUSPENDED");
        userRepository.save(user);

        auditLogService.logAction(systemName, "USER_SUSPENDED", adminUsername,
                String.format("{\"userId\":\"%d\",\"targetUser\":\"%s\"}", userId, user.getUsername()),
                UUID.randomUUID().toString());
    }

    /**
     * Activate user account
     */
    @Transactional
    public void activateUser(Long userId, String systemName, String adminUsername) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        user.setStatus("ACTIVE");
        userRepository.save(user);

        auditLogService.logAction(systemName, "USER_ACTIVATED", adminUsername,
                String.format("{\"userId\":\"%d\",\"targetUser\":\"%s\"}", userId, user.getUsername()),
                UUID.randomUUID().toString());
    }

    /**
     * Soft delete user
     */
    @Transactional
    public void deleteUser(Long userId, String systemName, String adminUsername) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        user.setStatus("INACTIVE");
        user.setDeletedAt(LocalDateTime.now());
        userRepository.save(user);

        auditLogService.logAction(systemName, "USER_DELETED", adminUsername,
                String.format("{\"userId\":\"%d\",\"targetUser\":\"%s\"}", userId, user.getUsername()),
                UUID.randomUUID().toString());
    }

    /**
     * Add role to user
     */
    @Transactional
    public void addRole(Long userId, String role, String systemName, String adminUsername) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        user.addRole(role);
        userRepository.save(user);

        auditLogService.logAction(systemName, "ROLE_ADDED", adminUsername,
                String.format("{\"userId\":\"%d\",\"targetUser\":\"%s\",\"role\":\"%s\"}",
                        userId, user.getUsername(), role), UUID.randomUUID().toString());
    }

    /**
     * Remove role from user
     */
    @Transactional
    public void removeRole(Long userId, String role, String systemName, String adminUsername) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        user.removeRole(role);
        userRepository.save(user);

        auditLogService.logAction(systemName, "ROLE_REMOVED", adminUsername,
                String.format("{\"userId\":\"%d\",\"targetUser\":\"%s\",\"role\":\"%s\"}",
                        userId, user.getUsername(), role), UUID.randomUUID().toString());
    }

    /**
     * Verify user email
     */
    @Transactional
    public void verifyEmail(Long userId, String systemName) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        user.setEmailVerified(true);
        userRepository.save(user);

        auditLogService.logAction(systemName, "EMAIL_VERIFIED", user.getUsername(),
                String.format("{\"userId\":\"%d\"}", userId), UUID.randomUUID().toString());
    }

    /**
     * Verify user phone
     */
    @Transactional
    public void verifyPhone(Long userId, String systemName) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        user.setPhoneVerified(true);
        userRepository.save(user);

        auditLogService.logAction(systemName, "PHONE_VERIFIED", user.getUsername(),
                String.format("{\"userId\":\"%d\"}", userId), UUID.randomUUID().toString());
    }

    /**
     * Increment failed login attempts
     */
    @Transactional
    public void incrementFailedLoginAttempts(Long userId, String systemName) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        int attempts = user.getFailedLoginAttempts() + 1;
        user.setFailedLoginAttempts(attempts);

        // Auto-lock after 5 failed attempts
        if (attempts >= 5) {
            user.setStatus("LOCKED");
            user.setLockedUntil(LocalDateTime.now().plusHours(1)); // Lock for 1 hour
            auditLogService.logAction(systemName, "USER_AUTO_LOCKED", user.getUsername(),
                    String.format("{\"userId\":\"%d\",\"attempts\":\"%d\"}", userId, attempts),
                    UUID.randomUUID().toString());
        }

        userRepository.save(user);
    }

    /**
     * Reset failed login attempts
     */
    @Transactional
    public void resetFailedLoginAttempts(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        user.setFailedLoginAttempts(0);
        userRepository.save(user);
    }

    /**
     * Update last login time
     */
    @Transactional
    public void updateLastLogin(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        user.setLastLoginAt(LocalDateTime.now());
        userRepository.save(user);
    }

    /**
     * Validate password strength
     */
    public boolean isPasswordStrong(String password) {
        // At least 8 characters, 1 uppercase, 1 lowercase, 1 digit, 1 special char
        return password != null
                && password.length() >= 8
                && password.matches(".*[A-Z].*")
                && password.matches(".*[a-z].*")
                && password.matches(".*\\d.*")
                && password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?].*");
    }

    /**
     * Verify password matches user's hash
     */
    public boolean verifyPassword(Long userId, String password) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return passwordEncoder.matches(password, user.getPasswordHash());
    }
}
