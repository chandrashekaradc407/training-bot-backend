package com.ai.trainingbot.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuizResultResponse {

    private Long attemptId;

    private Integer totalScore;

    private Integer obtainedScore;

    private Boolean passed;
}