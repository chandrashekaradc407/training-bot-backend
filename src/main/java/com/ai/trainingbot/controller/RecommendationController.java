package com.ai.trainingbot.controller;

import com.ai.trainingbot.dto.response.ApiResponse;
import com.ai.trainingbot.entity.User;
import com.ai.trainingbot.repository.UserRepository;
import com.ai.trainingbot.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/recommendations")
@RequiredArgsConstructor
public class RecommendationController {

    private final RecommendationService service;
    private final UserRepository userRepository;

    @GetMapping("/{userId}")
    public Mono<ApiResponse<?>> recommendations(
            @PathVariable Long userId
    ) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"
                        )
                );

        return service.generate(user)
                .map(response ->
                        ApiResponse.builder()
                                .success(true)
                                .message(
                                        "Recommendations fetched"
                                )
                                .data(response)
                                .build()
                );
    }
}