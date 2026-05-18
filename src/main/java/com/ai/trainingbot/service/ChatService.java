package com.ai.trainingbot.service;

import com.ai.trainingbot.ai.orchestrator.AIOrchestrator;
import com.ai.trainingbot.dto.request.ChatRequest;
import com.ai.trainingbot.dto.response.ChatResponse;
import com.ai.trainingbot.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final AIOrchestrator orchestrator;

    public Mono<ChatResponse> chat(
            ChatRequest request,
            User user
    ) {
        return orchestrator.process(request, user);
    }
}