package com.example.ClubQRScanner.service;

import com.example.ClubQRScanner.exception.InvalidQrCodeException;
import com.example.ClubQRScanner.exception.UserNotFoundException;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.mockito.junit.jupiter.MockitoExtension;
import com.example.ClubQRScanner.dto.authorization.AuthorizationRequest;
import com.example.ClubQRScanner.dto.authorization.AuthorizationResponse;
import com.example.ClubQRScanner.dto.qrcode.QrCodeResponse;
import com.example.ClubQRScanner.dto.user.UserResponse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;




@ExtendWith(MockitoExtension.class)
class AuthorizationServiceTest {

    @Mock
    private UserService userService;

    @Mock
    private QrCodeService qrCodeService;

    @InjectMocks
    private AuthorizationService authorizationService;


    @Test
    void authorizeByQrCode_shouldReturnUserAndGenerateNewQrCode() {

        UUID code = UUID.randomUUID();

        AuthorizationRequest request = new AuthorizationRequest(code);

        QrCodeResponse qrCode = new QrCodeResponse(
                16L,
                18L,
                code,
                false,
                LocalDateTime.now(),
                null
        );

        UserResponse user = new UserResponse(
                18L,
                "Иванов",
                "Иван",
                "Иванович"
        );

        when(qrCodeService.findValidQrCode(code)).thenReturn(Optional.of(qrCode));
        when(userService.findUserById(18L)).thenReturn(Optional.of(user));

        AuthorizationResponse response = authorizationService.authorizeByQrCode(request);
        assertEquals("Иванов", response.lastName());
        assertEquals("Иван", response.firstName());
        assertEquals("Иванович", response.middleName());
        verify(qrCodeService).markAsUsed(16L);
        verify(qrCodeService).generateNewQrCode(18L);

    }

    @Test
    void authorizeByQrCode_shouldThrowExceptionWhenQrCodeIsInvalid() {

        UUID code = UUID.randomUUID();

        AuthorizationRequest request = new AuthorizationRequest(code);

        when(qrCodeService.findValidQrCode(code)).thenReturn(Optional.empty());

        assertThrows(InvalidQrCodeException.class, () -> authorizationService.authorizeByQrCode(request));

        verifyNoInteractions(userService);
        verify(qrCodeService, never()).markAsUsed(anyLong());
        verify(qrCodeService, never()).generateNewQrCode(anyLong());
    }


    @Test
    void authorizeByQrCode_shouldThrowExceptionWhenUserIsNotFound() {

        UUID code = UUID.randomUUID();

        AuthorizationRequest request = new AuthorizationRequest(code);

        QrCodeResponse qrCode = new QrCodeResponse(
                16L, 18L, code, false, LocalDateTime.now(), null
        );

        when(qrCodeService.findValidQrCode(code)).thenReturn(Optional.of(qrCode));

        when(userService.findUserById(18L)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> authorizationService.authorizeByQrCode(request));

        verify(qrCodeService, never()).markAsUsed(anyLong());
        verify(qrCodeService, never()).generateNewQrCode(anyLong());
    }

}