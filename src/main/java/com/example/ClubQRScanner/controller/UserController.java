package com.example.ClubQRScanner.controller;


import com.example.ClubQRScanner.dto.user.CreateUserRequest;
import com.example.ClubQRScanner.dto.user.PatchUserRequest;
import com.example.ClubQRScanner.dto.user.UpdateUserRequest;
import com.example.ClubQRScanner.dto.user.UserResponse;
import com.example.ClubQRScanner.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return ResponseEntity.ok(userService.findAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id){
        Optional<UserResponse> user = userService.findUserById(id);
        if (user.isPresent()){
            return ResponseEntity.ok(user.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<UserResponse> createUser (@Valid @RequestBody CreateUserRequest request){

        UserResponse user = userService.createNewUser(
                request.lastName(),
                request.firstName(),
                request.middleName()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(@PathVariable Long id, @Valid @RequestBody UpdateUserRequest request) {
        UserResponse user = userService.updateUser(
                id,
                request.lastName(),
                request.firstName(),
                request.middleName()
        );

        return ResponseEntity.ok(user);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<UserResponse> patchUser(@PathVariable Long id, @Valid @RequestBody PatchUserRequest request) {

        UserResponse user = userService.patchUser(id, request);

        return ResponseEntity.ok(user);
    }



}
