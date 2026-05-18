package com.ai.trainingbot.controller;

import com.ai.trainingbot.dto.request.QuizAnswerRequest;
import com.ai.trainingbot.dto.request.QuizStartRequest;
import com.ai.trainingbot.dto.response.ApiResponse;
import com.ai.trainingbot.dto.response.QuizResultResponse;
import com.ai.trainingbot.entity.User;
import com.ai.trainingbot.repository.UserRepository;
import com.ai.trainingbot.service.QuizService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/quiz")
@RequiredArgsConstructor
public class QuizController {

    private final QuizService quizService;
    private final UserRepository userRepository;

    @PostMapping("/start")
    public ApiResponse<?> start(
            @RequestBody QuizStartRequest request,
            Authentication authentication
    ) {

        String email =
                authentication.getName();

        User user =
                userRepository.findByEmail(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"
                                )
                        );

        return ApiResponse.builder()
                .success(true)
                .message("Quiz started")
                .data(
                        quizService.startQuiz(
                                request,
                                user
                        )
                )
                .build();
    }

    @PostMapping("/answer")
    public ApiResponse<?> answer(
            @RequestBody QuizAnswerRequest request
    ) {

        return ApiResponse.builder()
                .success(true)
                .message("Answer submitted")
                .data(
                        quizService.submitAnswer(request)
                )
                .build();
    }

    @GetMapping("/result/{attemptId}")
    public ApiResponse<QuizResultResponse> result(
            @PathVariable Long attemptId
    ) {

        return ApiResponse.<QuizResultResponse>builder()
                .success(true)
                .message("Quiz result")
                .data(
                        quizService.result(attemptId)
                )
                .build();
    }
}