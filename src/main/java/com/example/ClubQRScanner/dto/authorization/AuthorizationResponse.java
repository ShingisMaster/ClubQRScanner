package com.example.ClubQRScanner.dto.authorization;

public record AuthorizationResponse(
        String lastName,
        String firstName,
        String middleName
) {
}