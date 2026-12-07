package com.example.ClubQRScanner.dto.qrcode;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateQrCodeRequest(
        @NotNull
        @Positive
        Long userId
) {}