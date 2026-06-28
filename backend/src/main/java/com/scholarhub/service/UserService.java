package com.scholarhub.service;

import com.scholarhub.dto.UserProfileResponse;

public interface UserService {

    UserProfileResponse getProfile(String email);

}