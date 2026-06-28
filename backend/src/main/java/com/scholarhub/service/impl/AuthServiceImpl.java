package com.scholarhub.service.impl;

import com.scholarhub.dto.AuthResponse;
import com.scholarhub.dto.LoginRequest;
import com.scholarhub.dto.RegisterRequest;
import com.scholarhub.entity.User;
import com.scholarhub.exception.DuplicateResourceException;
import com.scholarhub.exception.InvalidCredentialsException;
import com.scholarhub.exception.ResourceNotFoundException;
import com.scholarhub.repository.UserRepository;
import com.scholarhub.security.JwtService;
import com.scholarhub.service.AuthService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Override
    public String register(RegisterRequest request) {

        // Check if email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email already exists.");
        }

        // Create new user
        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role("STUDENT")
                .build();

        // Save user
        userRepository.save(user);

        return "User registered successfully!";
    }

    @Override
    public AuthResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new InvalidCredentialsException("Invalid password");
        }

        String token = jwtService.generateToken(user.getEmail());

        return AuthResponse.builder()
                .token(token)
                .type("Bearer")
                .build();
    }
}