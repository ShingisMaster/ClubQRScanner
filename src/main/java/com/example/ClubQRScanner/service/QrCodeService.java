package com.example.ClubQRScanner.service;

import com.example.ClubQRScanner.dto.AuthorizationResponse;
import com.example.ClubQRScanner.entity.QrCode;
import com.example.ClubQRScanner.entity.User;
import com.example.ClubQRScanner.repository.QrCodeRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.util.UUID;

@Service
public class QrCodeService {

    private final QrCodeRepository qrCodeRepository;

    public QrCodeService(QrCodeRepository qrCodeRepository) {
     this.qrCodeRepository = qrCodeRepository;


    }
    public Optional<QrCode> findValidQrCode(UUID code){
        return qrCodeRepository.findByCodeAndUsedFalse(code);
    }

    //мб сделать войд
    public QrCode generateNewQrCode (User user){

        UUID newCode = UUID.randomUUID();
        return qrCodeRepository.save(new QrCode(user,newCode));
    }

    @Transactional
    public AuthorizationResponse authorizeByQrCode (UUID code){
        Optional<QrCode> res = findValidQrCode(code);
        if (res.isPresent()) {

            QrCode qr = res.get();
            User user = qr.getUser();

            qr.setUsed(true);
            generateNewQrCode(user);

            return new AuthorizationResponse(user.getLastName(), user.getFirstName(), user.getMiddleName());

        }
        else {
            throw new RuntimeException("Ошибка авторизации: не валидный Qr");

        }

    }

}
