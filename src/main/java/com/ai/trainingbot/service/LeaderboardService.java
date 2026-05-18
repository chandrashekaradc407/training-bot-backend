package com.ai.trainingbot.service;

import com.ai.trainingbot.dto.response.LeaderboardDto;
import com.ai.trainingbot.entity.Leaderboard;
import com.ai.trainingbot.entity.QuizAttempt;
import com.ai.trainingbot.entity.User;
import com.ai.trainingbot.repository.LeaderboardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
@RequiredArgsConstructor
public class LeaderboardService {

    private final LeaderboardRepository leaderboardRepository;

    public void updateLeaderboard(User user, QuizAttempt attempt) {

        Leaderboard leaderboard = leaderboardRepository
                .findByUser(user)
                .orElse(new Leaderboard());

        leaderboard.setUser(user);

        // accumulate score (important)
        int newScore = (leaderboard.getScore() == null ? 0 : leaderboard.getScore())
                + attempt.getObtainedScore();

        leaderboard.setScore(newScore);

        leaderboardRepository.save(leaderboard);

        recalculateRanks();
    }

    public void recalculateRanks() {

        List<Leaderboard> list =
                leaderboardRepository.findAllByOrderByScoreDesc();

        int rank = 1;

        for (Leaderboard lb : list) {
            lb.setRankPosition(rank++);
        }

        leaderboardRepository.saveAll(list);
    }

    public List<LeaderboardDto> getLeaderboard() {

        AtomicInteger rankCounter =
                new AtomicInteger(1);

        return leaderboardRepository.findTop10ByOrderByScoreDesc()
                .stream()
                .map(leaderboard ->
                        map(
                                leaderboard,
                                rankCounter.getAndIncrement()
                        )
                )
                .toList();
    }

    private LeaderboardDto map(
            Leaderboard leaderboard,
            Integer rank
    ) {

        return LeaderboardDto.builder()
                .userId(
                        leaderboard.getUser().getId()
                )
                .userName(
                        leaderboard.getUser().getName()
                )
                .score(
                        leaderboard.getScore()
                )
                .rank(rank)
                .build();
    }
}