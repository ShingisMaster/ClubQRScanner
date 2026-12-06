
package com.example.ClubQRScanner.service;

import com.example.ClubQRScanner.dto.qrcode.QrCodeResponse;
import com.example.ClubQRScanner.dto.registration.RegistrationRequest;
import com.example.ClubQRScanner.dto.registration.RegistrationResponse;
import com.example.ClubQRScanner.dto.user.CreateUserRequest;
import com.example.ClubQRScanner.dto.user.UserResponse;
import com.example.ClubQRScanner.exception.UserNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RegistrationServiceTest {

    @Mock
    private UserService userService;

    @Mock
    private QrCodeService qrCodeService;

    @InjectMocks
    private RegistrationService registrationService;


    @Test
    void registerUser_shouldRegisterUserAndGenerateQrCode() {

        RegistrationRequest request = new RegistrationRequest("Иванов", "Иван", "Иванович");

        CreateUserRequest createUserRequest = new CreateUserRequest("Иванов", "Иван", "Иванович");

        UserResponse userResponse = new UserResponse(18L, "Иванов", "Иван", "Иванович");

        UUID code = UUID.randomUUID();
        LocalDateTime createdAt = LocalDateTime.now();

        QrCodeResponse qrCodeResponse = new QrCodeResponse(16L, 18L, code, false, createdAt, null);

        when(userService.createNewUser(createUserRequest)).thenReturn(userResponse);

        when(qrCodeService.generateNewQrCode(18L)).thenReturn(qrCodeResponse);

        RegistrationResponse response = registrationService.registerUser(request);

        assertEquals(userResponse, response.user());
        assertEquals(qrCodeResponse, response.qrCode());

        verify(userService).createNewUser(createUserRequest);
        verify(qrCodeService).generateNewQrCode(18L);
    }


    @Test
    void registerUser_shouldThrowExceptionWhenUserCreationFails() {

        RegistrationRequest request = new RegistrationRequest("Иванов", "Иван", "Иванович");

        CreateUserRequest createUserRequest = new CreateUserRequest("Иванов", "Иван", "Иванович");

        when(userService.createNewUser(createUserRequest)).thenThrow(new RuntimeException("Ошибка создания пользователя"));

        assertThrows(RuntimeException.class, () -> registrationService.registerUser(request));

        verify(userService).createNewUser(createUserRequest);
        verify(qrCodeService, never()).generateNewQrCode(18L);
    }


    @Test
    void registerUser_shouldThrowExceptionWhenQrCodeGenerationFails() {

        RegistrationRequest request = new RegistrationRequest("Иванов", "Иван", "Иванович");

        CreateUserRequest createUserRequest = new CreateUserRequest("Иванов", "Иван", "Иванович");

        UserResponse userResponse = new UserResponse(18L, "Иванов", "Иван", "Иванович");

        when(userService.createNewUser(createUserRequest)).thenReturn(userResponse);

        when(qrCodeService.generateNewQrCode(18L)).thenThrow(new UserNotFoundException("Пользователь не найден"));

        assertThrows(UserNotFoundException.class, () -> registrationService.registerUser(request));

        verify(userService).createNewUser(createUserRequest);
        verify(qrCodeService).generateNewQrCode(18L);
    }
}
