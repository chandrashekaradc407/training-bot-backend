package com.ai.trainingbot.analytics;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuizAnalytics {

    private Long quizId;

    private Integer totalAttempts;

    private Integer passedAttempts;

    private Integer failedAttempts;

    private Double averageScore;
}