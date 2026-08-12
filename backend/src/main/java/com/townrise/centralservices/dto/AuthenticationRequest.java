package com.townrise.centralservices.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Data
public class AuthenticationRequest {

    @NotBlank(message = "System name is required")
    private String systemName;

    @NotBlank(message = "Username is required")
    private String username;

    private String userId;

    private String email;

    private List<String> roles;

    private String ipAddress;

    private String userAgent;
}
