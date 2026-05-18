package com.ai.trainingbot.ai.evaluation;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EvaluationResult {

    private Integer score;

    private Boolean correct;

    private String feedback;
}