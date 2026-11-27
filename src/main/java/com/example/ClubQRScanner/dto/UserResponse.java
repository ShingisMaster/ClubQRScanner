package com.example.ClubQRScanner.dto;

public record UserResponse(
        Long id,
        String lastName,
        String firstName,
        String middleName
) {}