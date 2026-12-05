package com.example.ClubQRScanner.service;

import com.example.ClubQRScanner.dto.qrcode.PatchQrCodeRequest;
import com.example.ClubQRScanner.dto.qrcode.QrCodeResponse;
import com.example.ClubQRScanner.dto.qrcode.UpdateQrCodeRequest;
import com.example.ClubQRScanner.exception.QrCodeAlreadyUsedException;
import com.example.ClubQRScanner.entity.QrCode;
import com.example.ClubQRScanner.entity.User;
import com.example.ClubQRScanner.exception.QrCodeNotFoundException;
import com.example.ClubQRScanner.exception.UserNotFoundException;
import com.example.ClubQRScanner.repository.QrCodeRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import jakarta.persistence.EntityManager;
import com.example.ClubQRScanner.exception.QrCodeAlreadyUsedException;


import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class QrCodeService {

    private final QrCodeRepository qrCodeRepository;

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
    public List<QrCodeResponse> findAllByUserId(Long userId) {
        return qrCodeRepository.findAllByUserId(userId).stream().map(this::mapToResponse).toList();
    }

    @Transactional
    public Optional<QrCodeResponse> findValidQrCode(UUID code) {
        return qrCodeRepository.findByCodeAndUsedFalse(code).map(this::mapToResponse);
    }

    @Transactional
    public QrCodeResponse generateNewQrCode(Long userId) {
        User user = entityManager.find(User.class, userId);

        if (user == null) {
            throw new UserNotFoundException("Пользователь с ID " + userId + " не найден");
        }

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
            qrCodeRepository.saveAndFlush(qrCode);
        } else {
            throw new QrCodeNotFoundException("QR-код с ID " + qrCodeId + " не найден");
        }
    }

    @Transactional
    public void deleteQrCode(Long id) {

        Optional<QrCode> qrCodeOptional = qrCodeRepository.findById(id);
        if(qrCodeOptional.isPresent()){
            qrCodeRepository.delete(qrCodeOptional.get());
        }
        else {
            throw new QrCodeNotFoundException("QR-код с ID " + id + " не найден");
        }

    }

    @Transactional
    public QrCodeResponse updateQrCode(Long id, UpdateQrCodeRequest request){

        Optional<QrCode> qrCodeOptional = qrCodeRepository.findById(id);

        if (qrCodeOptional.isPresent()) {

            QrCode qrCode = qrCodeOptional.get();

            if (qrCode.isUsed() && Boolean.FALSE.equals(request.used())) {
                throw new QrCodeAlreadyUsedException(
                        "Использованный QR-код нельзя повторно активировать"
                );
            }

            qrCode.setCode(request.code());

            if (Boolean.TRUE.equals(request.used()) && !qrCode.isUsed()) {
                qrCode.setUsed(true);
            }

            return mapToResponse(qrCode);

        } else {
            throw new QrCodeNotFoundException("QR-код с ID " + id + " не найден");
        }
    }


    @Transactional
    public QrCodeResponse patchQrCode(Long id, PatchQrCodeRequest request) {

        Optional<QrCode> qrCodeOptional = qrCodeRepository.findById(id);

        if (qrCodeOptional.isEmpty()) {
            throw new QrCodeNotFoundException("QR-код с ID " + id + " не найден");
        }

        QrCode qrCode = qrCodeOptional.get();

        if (Boolean.FALSE.equals(request.used()) && qrCode.isUsed()) {
            throw new QrCodeAlreadyUsedException(
                    "Использованный QR-код нельзя повторно активировать"
            );
        }

        if (request.code() != null) {
            qrCode.setCode(request.code());
        }

        if (Boolean.TRUE.equals(request.used()) && !qrCode.isUsed()) {
            qrCode.setUsed(true);
        }

        return mapToResponse(qrCode);
    }


}
