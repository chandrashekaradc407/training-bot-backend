package com.ai.trainingbot.analytics;

import com.ai.trainingbot.dto.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
public class AnalyticsController {

    private final AnalyticsService service;

    @GetMapping("/users/{userId}")
    public ApiResponse<UserAnalytics> user(
            @PathVariable Long userId
    ) {

        return ApiResponse.<UserAnalytics>builder()
                .success(true)
                .message(
                        "User analytics fetched"
                )
                .data(
                        service.userAnalytics(
                                userId
                        )
                )
                .build();
    }

    @GetMapping("/quiz/{quizId}")
    public ApiResponse<QuizAnalytics> quiz(
            @PathVariable Long quizId
    ) {

        return ApiResponse.<QuizAnalytics>builder()
                .success(true)
                .message(
                        "Quiz analytics fetched"
                )
                .data(
                        service.quizAnalytics(
                                quizId
                        )
                )
                .build();
    }
}