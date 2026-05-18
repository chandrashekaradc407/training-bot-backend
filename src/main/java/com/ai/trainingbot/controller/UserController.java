package com.ai.trainingbot.controller;

import com.ai.trainingbot.dto.response.ApiResponse;
import com.ai.trainingbot.dto.response.UserScoreDto;
import com.ai.trainingbot.entity.User;
import com.ai.trainingbot.repository.UserRepository;
import com.ai.trainingbot.service.UserScoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository repository;
    private final UserScoreService userScoreService;

    @GetMapping("/{id}")
    public ApiResponse<User> getUser(
            @PathVariable Long id
    ) {

        User user =
                repository.findById(id)
                        .orElseThrow();

        return ApiResponse.<User>builder()
                .success(true)
                .message("User fetched")
                .data(user)
                .build();
    }

    @GetMapping("/{id}/scores")
    public ApiResponse<List<UserScoreDto>> scores(
            @PathVariable Long id
    ) {

        List<UserScoreDto> result = userScoreService.getUserScores(id);

        return ApiResponse.<List<UserScoreDto>>builder()
                .success(true)
                .message("Scores fetched successfully")
                .data(result)
                .build();
    }
}