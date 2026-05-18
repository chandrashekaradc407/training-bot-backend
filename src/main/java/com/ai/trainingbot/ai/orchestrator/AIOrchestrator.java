package com.ai.trainingbot.ai.orchestrator;

import com.ai.trainingbot.ai.memory.ConversationMemoryService;
import com.ai.trainingbot.ai.rag.RetrievalService;
import com.ai.trainingbot.dto.request.ChatRequest;
import com.ai.trainingbot.dto.response.ChatResponse;
import com.ai.trainingbot.entity.User;
import com.ai.trainingbot.enums.IntentType;
import com.ai.trainingbot.service.QuizService;
import com.ai.trainingbot.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
@Slf4j
public class AIOrchestrator {

    private final IntentClassifier intentClassifier;
    private final RetrievalService retrievalService;
    private final QuizService quizService;
    private final RecommendationService recommendationService;
    private final ConversationMemoryService memoryService;

    public Mono<ChatResponse> process(
            ChatRequest request,
            User user
    ) {

        IntentType intent =
                intentClassifier.classify(request.getMessage());

        return switch (intent) {

            case QUIZ -> quizService.handleQuiz(request, user);

            case RECOMMENDATION -> recommendationService.generate(user);

            case KNOWLEDGE -> retrievalService.answer(request, user);

            default -> retrievalService.answer(request, user);
        };
    }
}
