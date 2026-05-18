package com.ai.trainingbot.service;

import com.ai.trainingbot.dto.request.LoginRequest;
import com.ai.trainingbot.dto.request.SignupRequest;
import com.ai.trainingbot.dto.response.AuthResponse;
import com.ai.trainingbot.entity.User;
import com.ai.trainingbot.enums.Role;
import com.ai.trainingbot.repository.UserRepository;
import com.ai.trainingbot.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository repository;
    private final BCryptPasswordEncoder encoder;
    private final JwtService jwtService;

    public AuthResponse signup(SignupRequest request) {

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(
                        encoder.encode(request.getPassword())
                )
                .preferredLanguage(request.getPreferredLanguage())
                .role(Role.ROLE_USER)
                .createdDate(LocalDateTime.now())
                .build();

        repository.save(user);

        String token =
                jwtService.generateToken(user.getEmail());

        return AuthResponse.builder()
                .accessToken(token)
                .refreshToken(token)
                .build();
    }

    public AuthResponse login(LoginRequest request) {

        User user =
                repository.findByEmail(request.getEmail())
                        .orElseThrow();

        if (!encoder.matches(
                request.getPassword(),
                user.getPassword()
        )) {
            throw new RuntimeException("Invalid password");
        }

        String token =
                jwtService.generateToken(user.getEmail());

        return AuthResponse.builder()
                .accessToken(token)
                .refreshToken(token)
                .build();
    }
}