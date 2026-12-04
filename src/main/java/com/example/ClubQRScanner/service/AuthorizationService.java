package com.example.ClubQRScanner.service;


import com.example.ClubQRScanner.dto.authorization.AuthorizationRequest;
import com.example.ClubQRScanner.dto.authorization.AuthorizationResponse;
import com.example.ClubQRScanner.dto.qrcode.QrCodeResponse;
import com.example.ClubQRScanner.dto.user.UserResponse;
import com.example.ClubQRScanner.exception.InvalidQrCodeException;
import com.example.ClubQRScanner.exception.UserNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class AuthorizationService {

    private final UserService userService;
    private final QrCodeService qrCodeService;

    private AuthorizationResponse mapToResponse(String lastName, String firstName, String middleNmae) {
        return new AuthorizationResponse(lastName, firstName, middleNmae);
    }

    public AuthorizationService(UserService userService, QrCodeService qrCodeService) {
        this.userService = userService;
        this.qrCodeService = qrCodeService;
    }

    @Transactional
    public AuthorizationResponse authorizeByQrCode(AuthorizationRequest authorizationRequest) {

        Optional<QrCodeResponse> qrCodeResponse = qrCodeService.findValidQrCode(authorizationRequest.code());

        if (qrCodeResponse.isPresent()) {

            QrCodeResponse qrCode = qrCodeResponse.get();
            Optional<UserResponse> userResponse = userService.findUserById(qrCode.userId());

            if (userResponse.isPresent()) {
                UserResponse user = userResponse.get();
                qrCodeService.markAsUsed(qrCode.id());
                qrCodeService.generateNewQrCode(qrCode.userId());
                return mapToResponse(user.lastName(), user.firstName(), user.middleName());
            }
            else {
                throw new UserNotFoundException("Пользователь с ID " + qrCode.userId() + " не найден");
            }

        }
        else {
            throw new InvalidQrCodeException("QR-код недействителен или уже использован");
        }

    }




}
