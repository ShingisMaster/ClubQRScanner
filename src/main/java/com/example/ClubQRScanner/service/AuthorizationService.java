package com.example.ClubQRScanner.service;

import com.example.ClubQRScanner.dto.AuthorizationResponse;
import com.example.ClubQRScanner.entity.QrCode;
import com.example.ClubQRScanner.entity.User;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

public class AuthorizationService {





//    @Transactional
//    public AuthorizationResponse authorizeByQrCode (UUID code){
//        Optional<QrCode> res = findValidQrCode(code);
//        if (res.isPresent()) {
//
//            QrCode qr = res.get();
//            User user = qr.getUser();
//
//            qr.setUsed(true);
//            generateNewQrCode(user);
//
//            return new AuthorizationResponse(user.getLastName(), user.getFirstName(), user.getMiddleName());
//
//        }
//        else {
//            throw new RuntimeException("Ошибка авторизации: не валидный Qr");
//
//        }
//
//    }
}
