package com.townrise.centralservices.controllers;

import com.townrise.centralservices.dto.*;
import com.townrise.centralservices.entities.User;
import com.townrise.centralservices.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /**
     * Create a new user
     * POST /api/users
     */
    @PostMapping
    public ResponseEntity<ApiResponse<UserResponse>> createUser(
            @Valid @RequestBody UserCreateRequest request) {
        try {
            // Validate password strength
            if (!userService.isPasswordStrong(request.getPassword())) {
                return ResponseEntity.badRequest().body(ApiResponse.<UserResponse>builder()
                        .success(false)
                        .message("Password must be at least 8 characters with uppercase, lowercase, digit, and special character")
                        .build());
            }

            User user = userService.createUser(
                    request.getSystemName(),
                    request.getUsername(),
                    request.getEmail(),
                    request.getPassword(),
                    request.getFirstName(),
                    request.getLastName(),
                    request.getPhoneNumber(),
                    request.getRoles()
            );

            return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.<UserResponse>builder()
                    .success(true)
                    .message("User created successfully")
                    .data(UserResponse.fromUser(user))
                    .build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(ApiResponse.<UserResponse>builder()
                    .success(false)
                    .message(e.getMessage())
                    .build());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.<UserResponse>builder()
                            .success(false)
                            .message("Failed to create user: " + e.getMessage())
                            .build());
        }
    }

    /**
     * Get user by ID
     * GET /api/users/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> getUserById(@PathVariable Long id) {
        return userService.getUserById(id)
                .map(user -> ResponseEntity.ok(ApiResponse.<UserResponse>builder()
                        .success(true)
                        .message("User retrieved successfully")
                        .data(UserResponse.fromUser(user))
                        .build()))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.<UserResponse>builder()
                                .success(false)
                                .message("User not found")
                                .build()));
    }

    /**
     * Get user by username
     * GET /api/users/username/{username}
     */
    @GetMapping("/username/{username}")
    public ResponseEntity<ApiResponse<UserResponse>> getUserByUsername(@PathVariable String username) {
        return userService.getUserByUsername(username)
                .map(user -> ResponseEntity.ok(ApiResponse.<UserResponse>builder()
                        .success(true)
                        .message("User retrieved successfully")
                        .data(UserResponse.fromUser(user))
                        .build()))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.<UserResponse>builder()
                                .success(false)
                                .message("User not found")
                                .build()));
    }

    /**
     * Get user by email
     * GET /api/users/email/{email}
     */
    @GetMapping("/email/{email}")
    public ResponseEntity<ApiResponse<UserResponse>> getUserByEmail(@PathVariable String email) {
        return userService.getUserByEmail(email)
                .map(user -> ResponseEntity.ok(ApiResponse.<UserResponse>builder()
                        .success(true)
                        .message("User retrieved successfully")
                        .data(UserResponse.fromUser(user))
                        .build()))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.<UserResponse>builder()
                                .success(false)
                                .message("User not found")
                                .build()));
    }

    /**
     * Get all users for a specific system
     * GET /api/users/system/{systemName}
     */
    @GetMapping("/system/{systemName}")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getUsersBySystem(@PathVariable String systemName) {
        List<UserResponse> users = userService.getUsersBySystem(systemName).stream()
                .map(UserResponse::fromUser)
                .collect(Collectors.toList());

        return ResponseEntity.ok(ApiResponse.<List<UserResponse>>builder()
                .success(true)
                .message("Users retrieved successfully")
                .data(users)
                .build());
    }

    /**
     * Search users by keyword
     * GET /api/users/search?systemName=WHEEL_HUB&keyword=john
     */
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<UserResponse>>> searchUsers(
            @RequestParam String systemName,
            @RequestParam String keyword) {
        List<UserResponse> users = userService.searchUsers(systemName, keyword).stream()
                .map(UserResponse::fromUser)
                .collect(Collectors.toList());

        return ResponseEntity.ok(ApiResponse.<List<UserResponse>>builder()
                .success(true)
                .message("Search completed successfully")
                .data(users)
                .build());
    }

    /**
     * Update user information
     * PUT /api/users/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UserUpdateRequest request,
            @RequestHeader(value = "X-System-Name", required = false, defaultValue = "UNKNOWN") String systemName) {
        try {
            User user = userService.updateUser(
                    id,
                    request.getFirstName(),
                    request.getLastName(),
                    request.getPhoneNumber(),
                    request.getProfileImageUrl(),
                    systemName
            );

            return ResponseEntity.ok(ApiResponse.<UserResponse>builder()
                    .success(true)
                    .message("User updated successfully")
                    .data(UserResponse.fromUser(user))
                    .build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.<UserResponse>builder()
                            .success(false)
                            .message(e.getMessage())
                            .build());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.<UserResponse>builder()
                            .success(false)
                            .message("Failed to update user: " + e.getMessage())
                            .build());
        }
    }

    /**
     * Change user password
     * POST /api/users/{id}/change-password
     */
    @PostMapping("/{id}/change-password")
    public ResponseEntity<ApiResponse<Void>> changePassword(
            @PathVariable Long id,
            @Valid @RequestBody ChangePasswordRequest request) {
        try {
            // Validate new password strength
            if (!userService.isPasswordStrong(request.getNewPassword())) {
                return ResponseEntity.badRequest().body(ApiResponse.<Void>builder()
                        .success(false)
                        .message("New password must be at least 8 characters with uppercase, lowercase, digit, and special character")
                        .build());
            }

            userService.changePassword(id, request.getOldPassword(), request.getNewPassword(), request.getSystemName());

            return ResponseEntity.ok(ApiResponse.<Void>builder()
                    .success(true)
                    .message("Password changed successfully")
                    .build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.<Void>builder()
                            .success(false)
                            .message(e.getMessage())
                            .build());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.<Void>builder()
                            .success(false)
                            .message("Failed to change password: " + e.getMessage())
                            .build());
        }
    }

    /**
     * Lock user account (admin function)
     * POST /api/users/{id}/lock
     */
    @PostMapping("/{id}/lock")
    public ResponseEntity<ApiResponse<Void>> lockUser(
            @PathVariable Long id,
            @RequestParam(required = false) Integer hours,
            @RequestHeader(value = "X-System-Name", required = false, defaultValue = "UNKNOWN") String systemName,
            @RequestHeader(value = "X-Admin-Username", required = false, defaultValue = "SYSTEM") String adminUsername) {
        try {
            LocalDateTime lockUntil = hours != null
                    ? LocalDateTime.now().plusHours(hours)
                    : LocalDateTime.now().plusYears(100); // Permanent lock

            userService.lockUser(id, lockUntil, systemName, adminUsername);

            return ResponseEntity.ok(ApiResponse.<Void>builder()
                    .success(true)
                    .message("User locked successfully")
                    .build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.<Void>builder()
                            .success(false)
                            .message(e.getMessage())
                            .build());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.<Void>builder()
                            .success(false)
                            .message("Failed to lock user: " + e.getMessage())
                            .build());
        }
    }

    /**
     * Unlock user account (admin function)
     * POST /api/users/{id}/unlock
     */
    @PostMapping("/{id}/unlock")
    public ResponseEntity<ApiResponse<Void>> unlockUser(
            @PathVariable Long id,
            @RequestHeader(value = "X-System-Name", required = false, defaultValue = "UNKNOWN") String systemName,
            @RequestHeader(value = "X-Admin-Username", required = false, defaultValue = "SYSTEM") String adminUsername) {
        try {
            userService.unlockUser(id, systemName, adminUsername);

            return ResponseEntity.ok(ApiResponse.<Void>builder()
                    .success(true)
                    .message("User unlocked successfully")
                    .build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.<Void>builder()
                            .success(false)
                            .message(e.getMessage())
                            .build());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.<Void>builder()
                            .success(false)
                            .message("Failed to unlock user: " + e.getMessage())
                            .build());
        }
    }

    /**
     * Suspend user account (admin function)
     * POST /api/users/{id}/suspend
     */
    @PostMapping("/{id}/suspend")
    public ResponseEntity<ApiResponse<Void>> suspendUser(
            @PathVariable Long id,
            @RequestHeader(value = "X-System-Name", required = false, defaultValue = "UNKNOWN") String systemName,
            @RequestHeader(value = "X-Admin-Username", required = false, defaultValue = "SYSTEM") String adminUsername) {
        try {
            userService.suspendUser(id, systemName, adminUsername);

            return ResponseEntity.ok(ApiResponse.<Void>builder()
                    .success(true)
                    .message("User suspended successfully")
                    .build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.<Void>builder()
                            .success(false)
                            .message(e.getMessage())
                            .build());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.<Void>builder()
                            .success(false)
                            .message("Failed to suspend user: " + e.getMessage())
                            .build());
        }
    }

    /**
     * Activate user account (admin function)
     * POST /api/users/{id}/activate
     */
    @PostMapping("/{id}/activate")
    public ResponseEntity<ApiResponse<Void>> activateUser(
            @PathVariable Long id,
            @RequestHeader(value = "X-System-Name", required = false, defaultValue = "UNKNOWN") String systemName,
            @RequestHeader(value = "X-Admin-Username", required = false, defaultValue = "SYSTEM") String adminUsername) {
        try {
            userService.activateUser(id, systemName, adminUsername);

            return ResponseEntity.ok(ApiResponse.<Void>builder()
                    .success(true)
                    .message("User activated successfully")
                    .build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.<Void>builder()
                            .success(false)
                            .message(e.getMessage())
                            .build());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.<Void>builder()
                            .success(false)
                            .message("Failed to activate user: " + e.getMessage())
                            .build());
        }
    }

    /**
     * Delete user (soft delete)
     * DELETE /api/users/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(
            @PathVariable Long id,
            @RequestHeader(value = "X-System-Name", required = false, defaultValue = "UNKNOWN") String systemName,
            @RequestHeader(value = "X-Admin-Username", required = false, defaultValue = "SYSTEM") String adminUsername) {
        try {
            userService.deleteUser(id, systemName, adminUsername);

            return ResponseEntity.ok(ApiResponse.<Void>builder()
                    .success(true)
                    .message("User deleted successfully")
                    .build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.<Void>builder()
                            .success(false)
                            .message(e.getMessage())
                            .build());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.<Void>builder()
                            .success(false)
                            .message("Failed to delete user: " + e.getMessage())
                            .build());
        }
    }

    /**
     * Add role to user (admin function)
     * POST /api/users/{id}/roles/{role}
     */
    @PostMapping("/{id}/roles/{role}")
    public ResponseEntity<ApiResponse<Void>> addRole(
            @PathVariable Long id,
            @PathVariable String role,
            @RequestHeader(value = "X-System-Name", required = false, defaultValue = "UNKNOWN") String systemName,
            @RequestHeader(value = "X-Admin-Username", required = false, defaultValue = "SYSTEM") String adminUsername) {
        try {
            userService.addRole(id, role, systemName, adminUsername);

            return ResponseEntity.ok(ApiResponse.<Void>builder()
                    .success(true)
                    .message("Role added successfully")
                    .build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.<Void>builder()
                            .success(false)
                            .message(e.getMessage())
                            .build());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.<Void>builder()
                            .success(false)
                            .message("Failed to add role: " + e.getMessage())
                            .build());
        }
    }

    /**
     * Remove role from user (admin function)
     * DELETE /api/users/{id}/roles/{role}
     */
    @DeleteMapping("/{id}/roles/{role}")
    public ResponseEntity<ApiResponse<Void>> removeRole(
            @PathVariable Long id,
            @PathVariable String role,
            @RequestHeader(value = "X-System-Name", required = false, defaultValue = "UNKNOWN") String systemName,
            @RequestHeader(value = "X-Admin-Username", required = false, defaultValue = "SYSTEM") String adminUsername) {
        try {
            userService.removeRole(id, role, systemName, adminUsername);

            return ResponseEntity.ok(ApiResponse.<Void>builder()
                    .success(true)
                    .message("Role removed successfully")
                    .build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.<Void>builder()
                            .success(false)
                            .message(e.getMessage())
                            .build());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.<Void>builder()
                            .success(false)
                            .message("Failed to remove role: " + e.getMessage())
                            .build());
        }
    }

    /**
     * Verify user email
     * POST /api/users/{id}/verify-email
     */
    @PostMapping("/{id}/verify-email")
    public ResponseEntity<ApiResponse<Void>> verifyEmail(
            @PathVariable Long id,
            @RequestHeader(value = "X-System-Name", required = false, defaultValue = "UNKNOWN") String systemName) {
        try {
            userService.verifyEmail(id, systemName);

            return ResponseEntity.ok(ApiResponse.<Void>builder()
                    .success(true)
                    .message("Email verified successfully")
                    .build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.<Void>builder()
                            .success(false)
                            .message(e.getMessage())
                            .build());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.<Void>builder()
                            .success(false)
                            .message("Failed to verify email: " + e.getMessage())
                            .build());
        }
    }

    /**
     * Verify user phone
     * POST /api/users/{id}/verify-phone
     */
    @PostMapping("/{id}/verify-phone")
    public ResponseEntity<ApiResponse<Void>> verifyPhone(
            @PathVariable Long id,
            @RequestHeader(value = "X-System-Name", required = false, defaultValue = "UNKNOWN") String systemName) {
        try {
            userService.verifyPhone(id, systemName);

            return ResponseEntity.ok(ApiResponse.<Void>builder()
                    .success(true)
                    .message("Phone verified successfully")
                    .build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.<Void>builder()
                            .success(false)
                            .message(e.getMessage())
                            .build());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.<Void>builder()
                            .success(false)
                            .message("Failed to verify phone: " + e.getMessage())
                            .build());
        }
    }
}
