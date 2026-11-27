package com.example.ClubQRScanner.repository;

import com.example.ClubQRScanner.entity.QrCode;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface QrCodeRepository extends JpaRepository<QrCode, Long> {

    Optional<QrCode> findByCode (UUID code);

    Optional<QrCode> findByCodeAndUsedFalse (UUID code);
}
