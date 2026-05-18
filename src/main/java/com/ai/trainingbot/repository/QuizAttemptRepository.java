package com.ai.trainingbot.repository;


import com.ai.trainingbot.entity.QuizAttempt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Optional;

@Repository
public interface QuizAttemptRepository
        extends JpaRepository<QuizAttempt, Long> {

    List<QuizAttempt> findByUserId(Long userId);

    List<QuizAttempt> findByUserIdOrderByStartedAtDesc(Long userId);

    Optional<QuizAttempt>
    findTopByUserIdOrderByStartedAtDesc(
            Long userId
    );

    List<QuizAttempt>
    findTop5ByUserIdOrderByStartedAtDesc(
            Long userId
    );

    QuizAttempt findTopByUserIdOrderByCompletedAtDesc(Long userId);

}
