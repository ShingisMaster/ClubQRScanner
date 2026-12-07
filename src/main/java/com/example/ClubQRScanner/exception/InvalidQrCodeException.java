package com.example.ClubQRScanner.exception;

public class InvalidQrCodeException extends RuntimeException {

    public InvalidQrCodeException(String message) {
        super(message);
    }
}