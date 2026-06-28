package com.scholarhub.controller;

import com.scholarhub.common.ApiResponse;
import com.scholarhub.dto.UserProfileResponse;
import com.scholarhub.service.UserService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/profile")
    public ResponseEntity<ApiResponse<?>> getProfile(
            Authentication authentication) {

        String email = authentication.getName();

        UserProfileResponse profile =
                userService.getProfile(email);

        ApiResponse<?> response = ApiResponse.builder()
                .success(true)
                .message("Profile fetched successfully")
                .data(profile)
                .build();

        return ResponseEntity.ok(response);

    }

}