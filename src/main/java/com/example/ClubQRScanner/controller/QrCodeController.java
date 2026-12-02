package com.example.ClubQRScanner.controller;

import com.example.ClubQRScanner.dto.qrcode.CreateQrCodeRequest;
import com.example.ClubQRScanner.dto.qrcode.PatchQrCodeRequest;
import com.example.ClubQRScanner.dto.qrcode.QrCodeResponse;
import com.example.ClubQRScanner.dto.qrcode.UpdateQrCodeRequest;
import com.example.ClubQRScanner.service.QrCodeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Optional;
//проверки на возврат состояний?
@RestController
@RequestMapping("/api/qr-codes")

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

    @PostMapping
    public ResponseEntity<QrCodeResponse> createQrCode(@Valid @RequestBody CreateQrCodeRequest request) {

        QrCodeResponse qrCode = qrCodeService.generateNewQrCode(request.userId());

        return ResponseEntity.status(HttpStatus.CREATED).body(qrCode);
    }

    @PutMapping("/{id}")
    public ResponseEntity<QrCodeResponse> updateQrCode(@PathVariable Long id, @Valid @RequestBody UpdateQrCodeRequest request) {

        QrCodeResponse qrCode = qrCodeService.updateQrCode(id, request);

        return ResponseEntity.ok(qrCode);
    }


    @PatchMapping("/{id}")
    public ResponseEntity<QrCodeResponse> patchQrCode(@PathVariable Long id, @Valid @RequestBody PatchQrCodeRequest request) {

        QrCodeResponse qrCode = qrCodeService.patchQrCode(id, request);

        return ResponseEntity.ok(qrCode);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQrCode(@PathVariable Long id) {

        qrCodeService.deleteQrCode(id);

        return ResponseEntity.noContent().build();
    }
}