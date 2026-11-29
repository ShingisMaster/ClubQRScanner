package com.example.ClubQRScanner.dto.qrcode;


import java.util.UUID;

public record QrCodeResponse(
        Long id,
        Long userId,
        UUID code,
        boolean used
) {}