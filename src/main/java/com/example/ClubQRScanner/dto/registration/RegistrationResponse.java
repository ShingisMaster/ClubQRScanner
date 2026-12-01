package com.example.ClubQRScanner.dto.registration;

public record RegistrationResponse(
        Long id,
        String lastName,
        String firstName,
        String middleName
) {}