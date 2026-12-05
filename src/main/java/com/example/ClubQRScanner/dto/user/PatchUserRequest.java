package com.example.ClubQRScanner.dto.user;

import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;


public record PatchUserRequest(
        @Size(max = 100)
        @Pattern(regexp = ".*\\S.*")
        String lastName,

        @Size(max = 100)
        @Pattern(regexp = ".*\\S.*")
        String firstName,

        @Size(max = 100)
        @Pattern(regexp = ".*\\S.*|")
        String middleName
) {}