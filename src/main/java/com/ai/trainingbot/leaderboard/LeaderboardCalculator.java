package com.ai.trainingbot.leaderboard;

import com.ai.trainingbot.entity.QuizAttempt;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class LeaderboardCalculator {

    public Integer totalScore(
            List<QuizAttempt> attempts
    ) {

        return attempts.stream()
                .mapToInt(
                        QuizAttempt::getObtainedScore
                )
                .sum();
    }
}