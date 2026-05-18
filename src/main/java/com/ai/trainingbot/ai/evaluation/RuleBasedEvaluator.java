package com.ai.trainingbot.ai.evaluation;

import com.ai.trainingbot.entity.QuizQuestion;
import org.springframework.stereotype.Component;

@Component
public class RuleBasedEvaluator
        implements EvaluationStrategy {

    @Override
    public EvaluationResult evaluate(
            QuizQuestion question,
            UserAnswer answer
    ) {

        boolean correct =
                question.getCorrectAnswer()
                        .equalsIgnoreCase(
                                answer.getAnswer()
                        );

        return EvaluationResult.builder()
                .correct(correct)
                .score(
                        correct
                                ? question.getMarks()
                                : 0
                )
                .feedback(
                        correct
                                ? "Correct Answer"
                                : "Incorrect Answer"
                )
                .build();
    }
}