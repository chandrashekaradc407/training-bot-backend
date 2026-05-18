package com.ai.trainingbot.repository;

import com.ai.trainingbot.entity.Leaderboard;
import com.ai.trainingbot.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LeaderboardRepository
        extends JpaRepository<Leaderboard, Long> {

    List<Leaderboard> findTop10ByOrderByScoreDesc();


    List<Leaderboard> findAllByOrderByScoreDesc();

    Optional<Leaderboard> findByUser(User user);
}