package com.ai.trainingbot.controller;

import com.ai.trainingbot.dto.request.LoginRequest;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class AuthControllerTest {

    @Test
    void loginTest() {

        LoginRequest request =
                new LoginRequest();

        request.setEmail("admin@test.com");
        request.setPassword("password");
    }
}