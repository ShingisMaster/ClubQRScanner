package com.example.ClubQRScanner.repository;

import com.example.ClubQRScanner.entity.QrCode;
import org.springframework.data.jpa.repository.JpaRepository;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.Lock;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface QrCodeRepository extends JpaRepository<QrCode, Long> {

    Optional<QrCode> findByCode (UUID code);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<QrCode> findByCodeAndUsedFalse (UUID code);

    public List<QrCode> findAllByUserId(Long userId);


}
