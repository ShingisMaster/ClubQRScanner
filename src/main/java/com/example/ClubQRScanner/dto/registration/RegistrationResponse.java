package com.example.ClubQRScanner.dto.registration;

import com.example.ClubQRScanner.dto.qrcode.QrCodeResponse;
import com.example.ClubQRScanner.dto.user.UserResponse;

public record RegistrationResponse(
        UserResponse user,
        QrCodeResponse qrCode
) {}