package com.ai.trainingbot.service;

import com.ai.trainingbot.dto.response.ChatResponse;
import com.ai.trainingbot.entity.Leaderboard;
import com.ai.trainingbot.entity.QuizAttempt;
import com.ai.trainingbot.entity.User;
import com.ai.trainingbot.repository.LeaderboardRepository;
import com.ai.trainingbot.repository.QuizAttemptRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConversationQueryService {

    private final QuizAttemptRepository quizAttemptRepository;

    private final LeaderboardRepository leaderboardRepository;

    public Mono<ChatResponse> latestQuizResult(
            User user
    ) {

        QuizAttempt attempt =
                quizAttemptRepository
                        .findTopByUserIdOrderByStartedAtDesc(
                                user.getId()
                        )
                        .orElse(null);

        if (attempt == null) {

            return Mono.just(
                    ChatResponse.builder()
                            .response(
                                    "You have not attempted any quiz yet."
                            )
                            .source("DATABASE")
                            .language("ENGLISH")
                            .build()
            );
        }

        String response = """
                Your latest quiz was "%s".
                
                You scored %d out of %d.
                
                Result: %s
                """
                .formatted(
                        attempt.getQuiz().getTitle(),
                        attempt.getObtainedScore(),
                        attempt.getTotalScore(),
                        attempt.getPassed()
                                ? "PASSED ✅"
                                : "FAILED ❌"
                );

        return Mono.just(
                ChatResponse.builder()
                        .response(response)
                        .source("DATABASE")
                        .language("ENGLISH")
                        .build()
        );
    }

    public Mono<ChatResponse> leaderboard() {

        List<Leaderboard> leaderboard =
                leaderboardRepository
                        .findTop10ByOrderByScoreDesc();

        if (leaderboard.isEmpty()) {

            return Mono.just(
                    ChatResponse.builder()
                            .response(
                                    "Leaderboard is currently empty."
                            )
                            .source("DATABASE")
                            .language("ENGLISH")
                            .build()
            );
        }

        StringBuilder builder =
                new StringBuilder();

        builder.append(
                "🏆 Current Leaderboard\n\n"
        );

        int rank = 1;

        for (Leaderboard entry : leaderboard) {

            builder.append(rank)
                    .append(". ")
                    .append(entry.getUser().getName())
                    .append(" - ")
                    .append(entry.getScore())
                    .append(" points\n");

            rank++;
        }

        return Mono.just(
                ChatResponse.builder()
                        .response(builder.toString())
                        .source("DATABASE")
                        .language("ENGLISH")
                        .build()
        );
    }

    public Mono<ChatResponse> quizHistory(
            User user
    ) {

        List<QuizAttempt> attempts =
                quizAttemptRepository
                        .findTop5ByUserIdOrderByStartedAtDesc(
                                user.getId()
                        );

        if (attempts.isEmpty()) {

            return Mono.just(
                    ChatResponse.builder()
                            .response(
                                    "No quiz history found."
                            )
                            .source("DATABASE")
                            .language("ENGLISH")
                            .build()
            );
        }

        StringBuilder builder =
                new StringBuilder();

        builder.append(
                "📚 Your Recent Quiz Attempts\n\n"
        );

        for (QuizAttempt attempt : attempts) {

            builder.append("Quiz: ")
                    .append(attempt.getQuiz().getTitle())
                    .append("\n");

            builder.append("Score: ")
                    .append(attempt.getObtainedScore())
                    .append("/")
                    .append(attempt.getTotalScore())
                    .append("\n");

            builder.append("Result: ")
                    .append(
                            attempt.getPassed()
                                    ? "PASSED ✅"
                                    : "FAILED ❌"
                    )
                    .append("\n\n");
        }

        return Mono.just(
                ChatResponse.builder()
                        .response(builder.toString())
                        .source("DATABASE")
                        .language("ENGLISH")
                        .build()
        );
    }
}