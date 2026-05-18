package com.ai.trainingbot.ai.orchestrator;

import com.ai.trainingbot.enums.IntentType;
import org.springframework.stereotype.Service;
import org.springframework.stereotype.Component;

@Component
public class IntentClassifier {

    public IntentType classify(String message) {

        String lower =
                message.toLowerCase();

        if (
                lower.contains("leaderboard")
                        || lower.contains("top users")
                        || lower.contains("rank")
        ) {
            return IntentType.LEADERBOARD;
        }

        if (
                lower.contains("last quiz")
                        || lower.contains("my score")
                        || lower.contains("how did i do")
                        || lower.contains("my performance")
        ) {
            return IntentType.USER_SCORE;
        }

        if (
                lower.contains("quiz history")
                        || lower.contains("attempt history")
        ) {
            return IntentType.QUIZ_HISTORY;
        }

        if (
                lower.contains("recommend")
        ) {
            return IntentType.RECOMMENDATION;
        }

        if (
                lower.contains("quiz")
        ) {
            return IntentType.QUIZ;
        }

        return IntentType.KNOWLEDGE;
    }
}