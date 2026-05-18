package com.ai.trainingbot.ai.orchestrator;

import com.ai.trainingbot.enums.IntentType;
import org.springframework.stereotype.Service;

@Service
public class IntentClassifier {

    public IntentType classify(String message) {

        String lower = message.toLowerCase();

        if (lower.contains("quiz")) {
            return IntentType.QUIZ;
        }

        if (lower.contains("leaderboard")) {
            return IntentType.LEADERBOARD;
        }

        if (lower.contains("recommend")) {
            return IntentType.RECOMMENDATION;
        }

        return IntentType.KNOWLEDGE;
    }
}