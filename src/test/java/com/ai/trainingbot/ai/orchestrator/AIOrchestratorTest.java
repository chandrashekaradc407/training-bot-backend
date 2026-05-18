package com.ai.trainingbot.ai.orchestrator;

import com.ai.trainingbot.ai.rag.RetrievalService;
import com.ai.trainingbot.dto.request.ChatRequest;
import com.ai.trainingbot.dto.response.ChatResponse;
import com.ai.trainingbot.entity.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AIOrchestratorTest {

    @Mock
    private RetrievalService retrievalService;

    @InjectMocks
    private AIOrchestrator orchestrator;

    @Test
    void shouldRouteKnowledgeIntent() {

        ChatRequest request = new ChatRequest();

        request.setMessage("Explain Spring Boot");

        when(retrievalService.answer(any(), any()))
                .thenReturn(Mono.just(new ChatResponse()));

        Mono<ChatResponse> response =
                orchestrator.process(request, new User());

        StepVerifier.create(response)
                .expectNextCount(1)
                .verifyComplete();
    }
}