package com.example.ClubQRScanner.service;

import com.example.ClubQRScanner.dto.qrcode.QrCodeResponse;
import com.example.ClubQRScanner.dto.registration.RegistrationRequest;
import com.example.ClubQRScanner.dto.registration.RegistrationResponse;
import com.example.ClubQRScanner.dto.user.CreateUserRequest;
import com.example.ClubQRScanner.dto.user.UserResponse;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

@Service
public class RegistrationService {

    private final UserService userService;
    private final QrCodeService qrCodeService;

    private RegistrationResponse mapToResponse(UserResponse userResponse, QrCodeResponse qrCodeResponse) {
        return new RegistrationResponse(userResponse, qrCodeResponse);
    }

    public RegistrationService(UserService userService, QrCodeService qrCodeService) {
        this.userService = userService;
        this.qrCodeService = qrCodeService;
    }

    @Transactional
    public RegistrationResponse registerUser(RegistrationRequest request) {

        CreateUserRequest createUserRequest = new CreateUserRequest(request.lastName(), request.firstName(), request.middleName());
        UserResponse userResponse = userService.createNewUser(createUserRequest);
        QrCodeResponse qrCodeResponse = qrCodeService.generateNewQrCode(userResponse.id());
        return mapToResponse(userResponse,qrCodeResponse);

    }
}
