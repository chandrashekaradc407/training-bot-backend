package com.ai.trainingbot.controller;

import com.ai.trainingbot.dto.request.ChatRequest;
import com.ai.trainingbot.dto.response.ApiResponse;
import com.ai.trainingbot.entity.User;
import com.ai.trainingbot.repository.UserRepository;
import com.ai.trainingbot.service.ChatService;
import com.ai.trainingbot.streaming.SSEStreamingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;
    private final SSEStreamingService streamingService;
    private final UserRepository userRepository;

    @PostMapping
    public Mono<ApiResponse<?>> chat(
            @RequestBody ChatRequest request,
            Authentication authentication
    ) {

        String email =
                authentication.getName();

        User user =
                userRepository.findByEmail(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"
                                )
                        );

        return chatService.chat(request, user)
                .map(response ->
                        ApiResponse.builder()
                                .success(true)
                                .message("Success")
                                .data(response)
                                .build()
                );
    }

    @GetMapping(
            value = "/stream/old",
            produces =
                    MediaType.TEXT_EVENT_STREAM_VALUE
    )
    public Flux<String> streamOld(
            @RequestParam String message
    ) {

        return streamingService.stream(message);
    }

    @GetMapping(
            value = "/stream",
            produces = MediaType.TEXT_EVENT_STREAM_VALUE
    )
    public Flux<String> stream(
            @RequestParam String message,
            Authentication authentication
    ) {

        String email =
                authentication.getName();

        User user =
                userRepository.findByEmail(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"
                                )
                        );

        return chatService.stream(message, user);
    }
}