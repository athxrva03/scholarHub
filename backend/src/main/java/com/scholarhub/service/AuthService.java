package com.scholarhub.service;

import com.scholarhub.dto.AuthResponse;
import com.scholarhub.dto.LoginRequest;
import com.scholarhub.dto.RegisterRequest;
import com.scholarhub.security.JwtService;

public interface AuthService {

    String register(RegisterRequest request);
    AuthResponse login(LoginRequest request);

}