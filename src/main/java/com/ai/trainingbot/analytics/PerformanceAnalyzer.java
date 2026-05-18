package com.ai.trainingbot.analytics;

import com.ai.trainingbot.entity.QuizAttempt;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PerformanceAnalyzer {

    public String performanceLevel(
            List<QuizAttempt> attempts
    ) {

        double avg =
                attempts.stream()
                        .mapToInt(
                                QuizAttempt::getObtainedScore
                        )
                        .average()
                        .orElse(0);

        if (avg >= 80) {
            return "EXPERT";
        }

        if (avg >= 60) {
            return "INTERMEDIATE";
        }

        return "BEGINNER";
    }
}