package com.example.ClubQRScanner.dto;

public record AuthorizationResponse(
        String lastName,
        String firstName,
        String middleName
) {
}