package com.example.ClubQRScanner.dto.authorization;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record AuthorizationRequest(
        @NotNull UUID code
) {}