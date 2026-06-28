package com.scholarhub.controller;

import com.scholarhub.common.ApiResponse;
import com.scholarhub.dto.AuthResponse;
import com.scholarhub.dto.LoginRequest;
import com.scholarhub.dto.RegisterRequest;
import com.scholarhub.service.AuthService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<?>> register(
            @Valid @RequestBody RegisterRequest request) {
        String message = authService.register(request);
        ApiResponse<?> response = ApiResponse.builder()
                .success(true)
                .message(message)
                .build();
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<?>> login(
            @Valid @RequestBody LoginRequest request) {

        AuthResponse authResponse = authService.login(request);

        ApiResponse<?> response = ApiResponse.builder()
                .success(true)
                .message("Login successful")
                .data(authResponse)
                .build();

        return ResponseEntity.ok(response);
    }

}