package com.ai.trainingbot.controller;

import com.ai.trainingbot.dto.response.ApiResponse;
import com.ai.trainingbot.service.LeaderboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/leaderboard")
@RequiredArgsConstructor
public class LeaderboardController {

    private final LeaderboardService service;

    @GetMapping
    public ApiResponse<?> leaderboard() {

        return ApiResponse.builder()
                .success(true)
                .message("Leaderboard fetched")
                .data(service.getLeaderboard())
                .build();
    }
}