package com.ai.trainingbot.leaderboard;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class LeaderboardAnalytics {

    public Double averageScore(
            List<LeaderboardEntry> entries
    ) {

        return entries.stream()
                .mapToInt(
                        LeaderboardEntry::getScore
                )
                .average()
                .orElse(0);
    }

    public Integer highestScore(
            List<LeaderboardEntry> entries
    ) {

        return entries.stream()
                .mapToInt(
                        LeaderboardEntry::getScore
                )
                .max()
                .orElse(0);
    }
}