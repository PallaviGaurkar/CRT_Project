package com.tailor.tms.auth.controller;

import com.tailor.tms.auth.dto.RegisterUserRequest;
import com.tailor.tms.auth.dto.UserResponse;
import com.tailor.tms.auth.service.AuthService;
import com.tailor.tms.common.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ApiResponse<UserResponse> register(
            @Valid @RequestBody RegisterUserRequest request) {

        return new ApiResponse<>(
                true,
                "User registered successfully",
                authService.register(request)
        );
    }
}