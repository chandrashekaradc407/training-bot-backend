package com.ai.trainingbot.ai.orchestrator;

import com.ai.trainingbot.ai.rag.RetrievalService;
import com.ai.trainingbot.dto.request.ChatRequest;
import com.ai.trainingbot.dto.response.ChatResponse;
import com.ai.trainingbot.entity.User;
import com.ai.trainingbot.enums.IntentType;
import com.ai.trainingbot.service.ConversationQueryService;
import com.ai.trainingbot.service.QuizService;
import com.ai.trainingbot.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class AIOrchestrator {

    private final IntentClassifier intentClassifier;

    private final QuizService quizService;

    private final RecommendationService recommendationService;

    private final RetrievalService retrievalService;

    private final ConversationQueryService queryService;

    public Mono<ChatResponse> process(
            ChatRequest request,
            User user
    ) {

        IntentType intent =
                intentClassifier.classify(
                        request.getMessage()
                );

        return switch (intent) {

            case QUIZ -> quizService.handleQuiz(
                    request,
                    user
            );

            case RECOMMENDATION -> recommendationService.generate(
                    user
            );

            case LEADERBOARD -> queryService.leaderboard();

            case USER_SCORE -> queryService.latestQuizResult(
                    user
            );

            case QUIZ_HISTORY -> queryService.quizHistory(
                    user
            );

            case KNOWLEDGE -> retrievalService.answer(
                    request,
                    user
            );

            default -> retrievalService.answer(
                    request,
                    user
            );
        };
    }
}