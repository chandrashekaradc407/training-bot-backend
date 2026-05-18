package com.ai.trainingbot.analytics;

import com.ai.trainingbot.entity.QuizAttempt;
import com.ai.trainingbot.repository.QuizAttemptRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final QuizAttemptRepository
            attemptRepository;

    public UserAnalytics userAnalytics(
            Long userId
    ) {

        List<QuizAttempt> attempts =
                attemptRepository.findByUserId(
                        userId
                );

        int total =
                attempts.stream()
                        .mapToInt(
                                QuizAttempt::getObtainedScore
                        )
                        .sum();

        double average =
                attempts.stream()
                        .mapToInt(
                                QuizAttempt::getObtainedScore
                        )
                        .average()
                        .orElse(0);

        return UserAnalytics.builder()
                .userId(userId)
                .quizzesTaken(attempts.size())
                .totalScore(total)
                .averageScore(average)
                .strongestTopic("Spring Boot")
                .weakestTopic("SQL")
                .build();
    }

    public QuizAnalytics quizAnalytics(
            Long quizId
    ) {

        List<QuizAttempt> attempts =
                attemptRepository.findAll();

        int passed =
                (int) attempts.stream()
                        .filter(
                                QuizAttempt::getPassed
                        )
                        .count();

        int failed =
                attempts.size() - passed;

        double average =
                attempts.stream()
                        .mapToInt(
                                QuizAttempt::getObtainedScore
                        )
                        .average()
                        .orElse(0);

        return QuizAnalytics.builder()
                .quizId(quizId)
                .totalAttempts(attempts.size())
                .passedAttempts(passed)
                .failedAttempts(failed)
                .averageScore(average)
                .build();
    }
}