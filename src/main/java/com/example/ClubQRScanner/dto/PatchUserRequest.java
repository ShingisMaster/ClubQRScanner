package com.example.ClubQRScanner.dto;

import org.openapitools.jackson.nullable.JsonNullable;

public record PatchUserRequest(
        JsonNullable<String> lastName,
        JsonNullable<String> firstName,
        JsonNullable<String> middleName
) {}