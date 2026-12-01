package com.example.ClubQRScanner.dto.authorization;

public record AuthorizationRequest(
        String lastName,
        String firstName,
        String middleName
) {
}