package com.ai.trainingbot.ai.evaluation;

import dev.langchain4j.model.chat.ChatLanguageModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TextAnswerEvaluationService
        implements EvaluationStrategy {

    private final ChatLanguageModel model;

    @Override
    public EvaluationResult evaluate(
            com.ai.trainingbot.entity.QuizQuestion question,
            UserAnswer answer
    ) {

        String prompt = """
                Evaluate the following answer.

                Question:
                %s

                Expected Answer:
                %s

                User Answer:
                %s

                Give:
                1. Score out of %d
                2. Feedback
                """.formatted(
                question.getQuestion(),
                question.getCorrectAnswer(),
                answer.getAnswer(),
                question.getMarks()
        );

        String response =
                model.generate(prompt);

        int score =
                extractScore(
                        response,
                        question.getMarks()
                );

        return EvaluationResult.builder()
                .score(score)
                .correct(score > 0)
                .feedback(response)
                .build();
    }

    private int extractScore(
            String response,
            int max
    ) {

        try {

            String digits =
                    response.replaceAll("[^0-9]", "");

            int parsed =
                    Integer.parseInt(digits);

            return Math.min(parsed, max);

        } catch (Exception ex) {

            return 0;
        }
    }
}