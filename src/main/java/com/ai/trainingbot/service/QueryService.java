package com.ai.trainingbot.service;

import com.ai.trainingbot.entity.Leaderboard;
import com.ai.trainingbot.entity.QuizAttempt;
import com.ai.trainingbot.entity.User;
import com.ai.trainingbot.repository.LeaderboardRepository;
import com.ai.trainingbot.repository.QuizAttemptRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QueryService {

    private final QuizAttemptRepository quizAttemptRepository;
    private final LeaderboardRepository leaderboardRepository;

    public Flux<String> latestQuizResult(User user) {

        QuizAttempt attempt =
                quizAttemptRepository
                        .findTopByUserIdOrderByCompletedAtDesc(
                                user.getId()
                        );

        if (attempt == null) {
            return Flux.just("No quiz attempts found.");
        }

        double percentage =
                ((double) attempt.getObtainedScore()
                        / attempt.getTotalScore()) * 100;

        String response = """
                Your latest quiz result:

                Quiz: %s
                Score: %d/%d
                Percentage: %.2f%%
                Passed: %s
                """
                .formatted(
                        attempt.getQuiz().getTitle(),
                        attempt.getObtainedScore(),
                        attempt.getTotalScore(),
                        percentage,
                        attempt.getPassed() ? "Yes" : "No"
                );

        return streamWords(response);
    }

    public Flux<String> quizHistory(User user) {

        return Flux.fromIterable(
                        quizAttemptRepository.findByUserId(user.getId())
                )
                .map(attempt ->
                        attempt.getQuiz().getTitle()
                                + " -> "
                                + attempt.getObtainedScore()
                                + "/"
                                + attempt.getTotalScore()
                );
    }

    public Flux<String> leaderboard() {

        List<Leaderboard> leaderboardList =
                leaderboardRepository
                        .findTop10ByOrderByScoreDesc();

        if (leaderboardList.isEmpty()) {

            return Flux.just(
                    "Leaderboard is empty"
            );
        }

        return Flux.fromIterable(leaderboardList)
                .index()
                .map(tuple -> {

                    Long index =
                            tuple.getT1();

                    Leaderboard leaderboard =
                            tuple.getT2();

                    return String.format(
                            "%d. %s - %d points",
                            index + 1,
                            leaderboard.getUser().getName(),
                            leaderboard.getScore()
                    );
                });
    }

    private Flux<String> streamWords(String text) {

        return Flux.fromArray(text.split(" "))
                .delayElements(Duration.ofMillis(40))
                .map(word -> word + " ");
    }
}