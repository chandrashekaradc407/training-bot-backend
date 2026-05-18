package com.ai.trainingbot.ai.recommendation;

import com.ai.trainingbot.entity.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@Slf4j
public class LearningPathService {

    public List<String> generateLearningPath(
            User user
    ) {

        List<String> learningPath =
                new ArrayList<>();

        String weaknesses =
                Optional.ofNullable(
                        user.getWeaknesses()
                ).orElse("");

        if (weaknesses.contains("Java")) {

            learningPath.add(
                    "Complete Java Collections"
            );

            learningPath.add(
                    "Practice Java Streams"
            );
        }

        if (weaknesses.contains("Spring")) {

            learningPath.add(
                    "Learn Spring Security"
            );

            learningPath.add(
                    "Learn Spring WebFlux"
            );
        }

        if (weaknesses.contains("SQL")) {

            learningPath.add(
                    "Practice Query Optimization"
            );
        }

        if (learningPath.isEmpty()) {

            learningPath.add(
                    "Start Backend Fundamentals"
            );
        }

        log.info(
                "Generated learning path for user {}",
                user.getEmail()
        );

        return learningPath;
    }
}