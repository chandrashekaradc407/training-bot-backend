package com.ai.trainingbot.analytics;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserAnalytics {

    private Long userId;

    private Integer quizzesTaken;

    private Integer totalScore;

    private Double averageScore;

    private String strongestTopic;

    private String weakestTopic;
}