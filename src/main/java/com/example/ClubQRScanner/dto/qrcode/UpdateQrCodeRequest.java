package com.example.ClubQRScanner.dto.qrcode;

import jakarta.validation.constraints.NotNull;

public record UpdateQrCodeRequest(
        @NotNull Boolean used
) {
}