package com.ai.trainingbot.quiz;

import com.ai.trainingbot.ai.evaluation.*;
import com.ai.trainingbot.entity.QuizQuestion;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class QuizEngine {

    private final RuleBasedEvaluator
            ruleBasedEvaluator;

    private final TextAnswerEvaluationService
            textEvaluator;

    public EvaluationResult evaluate(
            QuizQuestion question,
            UserAnswer answer
    ) {

        return switch (
                question.getQuestionType()
                ) {

            case TEXT ->
                    textEvaluator.evaluate(
                            question,
                            answer
                    );

            default ->
                    ruleBasedEvaluator.evaluate(
                            question,
                            answer
                    );
        };
    }
}