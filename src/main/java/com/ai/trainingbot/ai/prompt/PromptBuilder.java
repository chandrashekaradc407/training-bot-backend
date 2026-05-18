package com.ai.trainingbot.ai.prompt;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PromptBuilder {

    public String buildChatPrompt(
            String context,
            String question
    ) {

        return PromptTemplates.SYSTEM_PROMPT
                + "\n"
                + PromptTemplates.CHAT_PROMPT
                .formatted(
                        context,
                        question
                );
    }

    public String buildEvaluationPrompt(
            String question,
            String expected,
            String actual
    ) {

        return PromptTemplates.QUIZ_EVALUATION
                .formatted(
                        question,
                        expected,
                        actual
                );
    }

    public String buildRecommendationPrompt(
            String weaknesses
    ) {

        return PromptTemplates.RECOMMENDATION_PROMPT
                .formatted(weaknesses);
    }
}