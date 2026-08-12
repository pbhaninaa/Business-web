package com.townrise.centralservices.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthenticationResponse {

    private boolean success;
    private String token;
    private String message;
    private LocalDateTime expiresAt;
    private String username;
    private String system;
}
