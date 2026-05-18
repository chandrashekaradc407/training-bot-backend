package com.ai.trainingbot.ai.evaluation;

import com.ai.trainingbot.entity.QuizQuestion;

public interface EvaluationStrategy {

    EvaluationResult evaluate(
            QuizQuestion question,
            UserAnswer answer
    );
}