package com.example.ClubQRScanner.dto.qrcode;

import java.time.LocalDateTime;
import java.util.UUID;

public record PatchQrCodeRequest(
        UUID code,
        Boolean used,
        LocalDateTime usedAt
) {}