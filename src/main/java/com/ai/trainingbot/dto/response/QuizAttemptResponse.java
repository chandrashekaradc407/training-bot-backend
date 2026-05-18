package com.ai.trainingbot.dto.response;

import com.ai.trainingbot.entity.Quiz;
import com.ai.trainingbot.entity.QuizAttempt;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class QuizAttemptResponse {
    private Long id;
    private Integer totalScore;
    private Integer obtainedScore;
    private Boolean passed;
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;

    private QuizResponse quiz;
    private String quizTitle;


    public static QuizAttemptResponse toResponse(QuizAttempt attempt) {
        return QuizAttemptResponse.builder()
                .id(attempt.getId())
                .totalScore(attempt.getTotalScore())
                .obtainedScore(attempt.getObtainedScore())
                .passed(attempt.getPassed())
                .startedAt(attempt.getStartedAt())
                .completedAt(attempt.getCompletedAt())
                .quiz(QuizResponse.toResponse(attempt.getQuiz()))
                .quizTitle(attempt.getQuiz().getTitle())
                .build();
    }
}