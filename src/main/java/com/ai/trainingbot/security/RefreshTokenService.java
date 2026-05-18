package com.ai.trainingbot.security;

import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class RefreshTokenService {

    private final ConcurrentHashMap<
            String,
            String
            > refreshTokens =
            new ConcurrentHashMap<>();

    public String createRefreshToken(
            String email
    ) {

        String token =
                UUID.randomUUID().toString();

        refreshTokens.put(
                token,
                email
        );

        return token;
    }

    public String validate(
            String token
    ) {

        return refreshTokens.get(token);
    }

    public void revoke(
            String token
    ) {

        refreshTokens.remove(token);
    }
}