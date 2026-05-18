package com.ai.trainingbot.ai.evaluation;

import com.ai.trainingbot.entity.QuizQuestion;
import org.springframework.stereotype.Service;

@Service
public class WeightedScoringService {

    public Integer calculate(
            QuizQuestion question,
            boolean correct
    ) {

        if (!correct) {
            return 0;
        }

        return question.getMarks()
                * question.getWeightage();
    }
}