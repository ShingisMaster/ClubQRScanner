package com.example.ClubQRScanner.controller;

import com.example.ClubQRScanner.dto.registration.RegistrationRequest;
import com.example.ClubQRScanner.dto.registration.RegistrationResponse;
import com.example.ClubQRScanner.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/registration")
public class RegistrationController {

    private final RegistrationService registrationService;

    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @PostMapping
    public ResponseEntity<RegistrationResponse> registerUser(@Valid @RequestBody RegistrationRequest request) {

        RegistrationResponse registration = registrationService.registerUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(registration);

    }

}
