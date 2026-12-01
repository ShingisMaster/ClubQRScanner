package com.example.ClubQRScanner.service;

import com.example.ClubQRScanner.dto.qrcode.QrCodeResponse;
import com.example.ClubQRScanner.entity.QrCode;
import com.example.ClubQRScanner.entity.User;
import com.example.ClubQRScanner.repository.QrCodeRepository;
import jakarta.persistence.PersistenceContext;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import jakarta.persistence.EntityManager;


import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class QrCodeService {

    private final QrCodeRepository qrCodeRepository;

    @PersistenceContext
    private final EntityManager entityManager;


    private QrCodeResponse mapToResponse(QrCode qr) {
        return new QrCodeResponse(
                qr.getId(),
                qr.getUser().getId(),
                qr.getCode(),
                qr.isUsed(),
                qr.getCreatedAt(),
                qr.getUsedAt()
        );
    }

    public QrCodeService(QrCodeRepository qrCodeRepository, EntityManager entityManager) {
     this.qrCodeRepository = qrCodeRepository;
     this.entityManager = entityManager;
    }

    @Transactional(readOnly = true)
    public Optional<QrCodeResponse> findById(Long id){
        return qrCodeRepository.findById(id).map(this::mapToResponse);
    }

    @Transactional(readOnly = true)
    public List<QrCodeResponse> findAllByUserId(Long userId){
        return qrCodeRepository.findAllByUserId(userId).stream().map(this::mapToResponse).toList();
    }

    @Transactional(readOnly = true)
    public Optional<QrCodeResponse> findValidQrCode(UUID code){
        return qrCodeRepository.findByCodeAndUsedFalse(code).map(this::mapToResponse);
    }

    @Transactional
    public QrCodeResponse generateNewQrCode(Long userId) {
        User user = entityManager.getReference(User.class, userId);
        UUID newCode = UUID.randomUUID();

        QrCode qrCode = qrCodeRepository.save(
                new QrCode(user, newCode)
        );

        return mapToResponse(qrCode);
    }


    @Transactional
    void markAsUsed(Long qrCodeId) {
        Optional<QrCode> qrCodeOptional = qrCodeRepository.findById(qrCodeId);

        if (qrCodeOptional.isPresent()) {
            QrCode qrCode = qrCodeOptional.get();
            qrCode.setUsed(true);
            qrCode.setUsedAt(LocalDateTime.now());
        } else {
            throw new RuntimeException("Ошибка пометки QR: QR-код не найден");
        }
    }

}
