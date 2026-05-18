package com.ai.trainingbot.ai.recommendation;

import com.ai.trainingbot.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class RecommendationEngine {

    private final LearningPathService
            learningPathService;

    public List<String> recommend(
            User user
    ) {

        return learningPathService
                .generateLearningPath(user);
    }
}