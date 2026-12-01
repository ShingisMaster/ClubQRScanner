package com.example.ClubQRScanner.controller;

import com.example.ClubQRScanner.dto.qrcode.QrCodeResponse;
import com.example.ClubQRScanner.service.QrCodeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/qr-codes")
//add put patch delete
public class QrCodeController {

    private final QrCodeService qrCodeService;

    public QrCodeController(QrCodeService qrCodeService) {
        this.qrCodeService = qrCodeService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<QrCodeResponse> getQrCodeById(@PathVariable Long id) {

        Optional<QrCodeResponse> qrCode = qrCodeService.findById(id);

        if (qrCode.isPresent()) {
            return ResponseEntity.ok(qrCode.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<QrCodeResponse>> getAllQrCodesByUserId(@PathVariable Long userId) {

        return ResponseEntity.ok(qrCodeService.findAllByUserId(userId));
    }
}