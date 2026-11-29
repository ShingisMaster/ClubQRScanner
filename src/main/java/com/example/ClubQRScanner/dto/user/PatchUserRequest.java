package com.example.ClubQRScanner.dto.user;

import jakarta.validation.constraints.Size;


public record PatchUserRequest(
        @Size(max = 100)
        String lastName,

        @Size(max = 100)
        String firstName,

        @Size(max = 100)
        String middleName
) {}