package com.ai.trainingbot.controller;

import com.ai.trainingbot.dto.request.LoginRequest;
import com.ai.trainingbot.dto.request.SignupRequest;
import com.ai.trainingbot.dto.response.ApiResponse;
import com.ai.trainingbot.dto.response.AuthResponse;
import com.ai.trainingbot.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public ApiResponse<AuthResponse> signup(
            @Valid @RequestBody SignupRequest request
    ) {

        return ApiResponse.<AuthResponse>builder()
                .success(true)
                .message("Signup successful")
                .data(authService.signup(request))
                .build();
    }

    @PostMapping("/login")
    public ApiResponse<AuthResponse> login(
            @Valid @RequestBody LoginRequest request
    ) {

        return ApiResponse.<AuthResponse>builder()
                .success(true)
                .message("Login successful")
                .data(authService.login(request))
                .build();
    }
}