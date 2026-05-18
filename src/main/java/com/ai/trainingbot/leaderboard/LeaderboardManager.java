package com.ai.trainingbot.leaderboard;

import com.ai.trainingbot.entity.*;
import com.ai.trainingbot.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@Service
@RequiredArgsConstructor
public class LeaderboardManager {

    private final UserRepository userRepository;

    private final QuizAttemptRepository
            attemptRepository;

    private final LeaderboardCalculator
            calculator;

    public List<LeaderboardEntry> generate() {

        List<User> users =
                userRepository.findAll();

        List<LeaderboardEntry> leaderboard =
                new ArrayList<>();

        for (User user : users) {

            List<QuizAttempt> attempts =
                    attemptRepository
                            .findByUserId(
                                    user.getId()
                            );

            Integer total =
                    calculator.totalScore(
                            attempts
                    );

            leaderboard.add(
                    LeaderboardEntry.builder()
                            .userId(user.getId())
                            .userName(user.getName())
                            .score(total)
                            .build()
            );
        }

        leaderboard.sort(
                Comparator.comparingInt(
                        LeaderboardEntry::getScore
                ).reversed()
        );

        AtomicInteger rank =
                new AtomicInteger(1);

        leaderboard.forEach(entry ->
                entry.setRank(
                        rank.getAndIncrement()
                )
        );

        return leaderboard;
    }
}