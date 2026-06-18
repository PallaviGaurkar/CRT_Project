package com.tailor.tms.auth.service;

import com.tailor.tms.auth.dto.RegisterUserRequest;
import com.tailor.tms.auth.dto.UserResponse;

public interface AuthService {

    UserResponse register(RegisterUserRequest request);
}