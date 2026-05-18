package com.ai.trainingbot.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserScoreDto {

    private Long attemptId;
    private Long quizId;
    private String quizTitle;

    private Integer totalScore;
    private Integer obtainedScore;

    private Boolean passed;

    private LocalDateTime startedAt;
    private LocalDateTime completedAt;
}