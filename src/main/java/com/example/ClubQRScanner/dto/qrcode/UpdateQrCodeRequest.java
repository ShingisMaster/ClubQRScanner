package com.example.ClubQRScanner.dto.qrcode;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.UUID;

public record UpdateQrCodeRequest(
        @NotNull UUID code,
        @NotNull Boolean used,
        LocalDateTime usedAt
) {
}