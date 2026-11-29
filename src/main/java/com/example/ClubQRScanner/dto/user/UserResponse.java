package com.example.ClubQRScanner.dto.user;

public record UserResponse(
        Long id,
        String lastName,
        String firstName,
        String middleName
) {}