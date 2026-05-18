package com.ai.trainingbot.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LeaderboardDto {

    private Long userId;

    private String userName;

    private Integer score;

    private Integer rank;
}