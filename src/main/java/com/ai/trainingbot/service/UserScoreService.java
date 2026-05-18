package com.ai.trainingbot.service;

import com.ai.trainingbot.dto.response.UserScoreDto;
import com.ai.trainingbot.entity.QuizAttempt;
import com.ai.trainingbot.repository.QuizAttemptRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserScoreService {

    private final QuizAttemptRepository quizAttemptRepository;

    public List<UserScoreDto> getUserScores(Long userId) {

        List<QuizAttempt> attempts =
                quizAttemptRepository.findByUserIdOrderByStartedAtDesc(userId);

        return attempts.stream()
                .map(a -> UserScoreDto.builder()
                        .attemptId(a.getId())
                        .quizId(a.getQuiz().getId())
                        .quizTitle(a.getQuiz().getTitle())
                        .totalScore(a.getTotalScore())
                        .obtainedScore(a.getObtainedScore())
                        .passed(a.getPassed())
                        .startedAt(a.getStartedAt())
                        .completedAt(a.getCompletedAt())
                        .build()
                )
                .collect(Collectors.toList());
    }
}