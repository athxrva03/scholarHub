package com.scholarhub.service.impl;

import com.scholarhub.dto.UserProfileResponse;
import com.scholarhub.entity.User;
import com.scholarhub.exception.ResourceNotFoundException;
import com.scholarhub.repository.UserRepository;
import com.scholarhub.service.UserService;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public UserProfileResponse getProfile(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        return UserProfileResponse.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .role(user.getRole())
                .build();

    }
}