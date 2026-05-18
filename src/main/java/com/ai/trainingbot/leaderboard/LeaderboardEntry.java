package com.ai.trainingbot.leaderboard;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LeaderboardEntry {

    private Long userId;

    private String userName;

    private Integer score;

    private Integer rank;
}