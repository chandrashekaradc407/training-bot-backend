package com.ai.trainingbot.quiz;

import com.ai.trainingbot.entity.QuizQuestion;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class AdaptiveQuizService {

    public QuizQuestion nextQuestion(
            List<QuizQuestion> questions,
            Integer currentScore
    ) {

        if (questions.isEmpty()) {
            return null;
        }

        if (currentScore >= 80) {

            return questions.stream()
                    .filter(q ->
                            q.getWeightage() >= 5
                    )
                    .findFirst()
                    .orElse(questions.get(0));
        }

        return questions.get(0);
    }
}