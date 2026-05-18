package com.ai.trainingbot.service;

import com.ai.trainingbot.dto.response.ChatResponse;
import com.ai.trainingbot.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class RecommendationService {

    public Mono<ChatResponse> generate(
            User user
    ) {

        String response = """
                Recommended Topics:
                1. Java Streams
                2. Spring Security
                3. SQL Optimization
                """;

        return Mono.just(
                ChatResponse.builder()
                        .response(response)
                        .source("Recommendation")
                        .language(
                                user.getPreferredLanguage()
                                        .name()
                        )
                        .build()
        );
    }
}