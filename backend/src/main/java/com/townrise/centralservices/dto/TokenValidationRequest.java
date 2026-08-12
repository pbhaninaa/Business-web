package com.townrise.centralservices.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TokenValidationRequest {

    @NotBlank(message = "System name is required")
    private String systemName;

    @NotBlank(message = "Token is required")
    private String token;

    private String ipAddress;

    private String userAgent;
}
