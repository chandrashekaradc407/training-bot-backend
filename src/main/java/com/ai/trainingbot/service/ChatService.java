package com.ai.trainingbot.service;

import com.ai.trainingbot.ai.orchestrator.AIOrchestrator;
import com.ai.trainingbot.ai.orchestrator.IntentClassifier;
import com.ai.trainingbot.ai.rag.RetrievalService;
import com.ai.trainingbot.dto.request.ChatRequest;
import com.ai.trainingbot.dto.response.ChatResponse;
import com.ai.trainingbot.entity.User;
import com.ai.trainingbot.enums.IntentType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final AIOrchestrator orchestrator;
    private final IntentClassifier intentClassifier;

    private final QueryService queryService;

    private final RetrievalService retrievalService;

    public Mono<ChatResponse> chat(
            ChatRequest request,
            User user
    ) {
        return orchestrator.process(request, user);
    }

    public Flux<String> stream(
            String message,
            User user
    ) {

        IntentType intent =
                intentClassifier.classify(message);

        return switch (intent) {

            case USER_SCORE ->
                    queryService.latestQuizResult(user);

            case QUIZ_HISTORY ->
                    queryService.quizHistory(user);

            case LEADERBOARD ->
                    queryService.leaderboard();

            default ->
                    retrievalService.answer(new ChatRequest("sesson_1", message),user)
                            .flatMapMany(response ->
                                    Flux.fromArray(
                                            response.getResponse()
                                                    .split(" ")
                                    )
                            );
        };
    }
}