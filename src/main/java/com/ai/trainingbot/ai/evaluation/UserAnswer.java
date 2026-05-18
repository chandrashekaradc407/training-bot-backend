package com.ai.trainingbot.ai.evaluation;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserAnswer {

    private Long questionId;

    private String answer;

    private Long userId;
}