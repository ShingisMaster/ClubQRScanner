package com.example.ClubQRScanner.exception;

public class QrCodeAlreadyUsedException extends RuntimeException {

    public QrCodeAlreadyUsedException(String message) {
        super(message);
    }
}