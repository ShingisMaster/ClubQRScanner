package com.example.ClubQRScanner.dto.qrcode;

import java.util.UUID;

public record PatchQrCodeRequest(
        UUID code,
        Boolean used
) {}