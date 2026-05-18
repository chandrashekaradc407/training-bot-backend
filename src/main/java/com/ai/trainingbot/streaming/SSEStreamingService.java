package com.ai.trainingbot.streaming;

import dev.langchain4j.model.chat.ChatLanguageModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class SSEStreamingService {

    private final ChatLanguageModel model;

    public Flux<String> stream(String message) {

        String response = model.generate(message);

        return Flux.fromArray(response.split(" "))
                .delayElements(Duration.ofMillis(40));
    }
}