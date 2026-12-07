package com.example.ClubQRScanner.controller;


import com.example.ClubQRScanner.dto.authorization.AuthorizationRequest;
import com.example.ClubQRScanner.dto.authorization.AuthorizationResponse;
import com.example.ClubQRScanner.service.AuthorizationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/authorization")
public class AuthorizationController {

    private final AuthorizationService authorizationService;

    public AuthorizationController(AuthorizationService authorizationService) {
        this.authorizationService = authorizationService;
    }

    @PostMapping
    public ResponseEntity<AuthorizationResponse> authorizeUserByQrCode (@Valid @RequestBody AuthorizationRequest request) {

        AuthorizationResponse authorization = authorizationService.authorizeByQrCode(request);
        return ResponseEntity.status(HttpStatus.OK).body(authorization);
    }

}
