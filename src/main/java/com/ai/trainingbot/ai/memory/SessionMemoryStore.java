package com.ai.trainingbot.ai.memory;

import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class SessionMemoryStore {

    private final Map<String, List<String>>
            sessionMemory =
            new ConcurrentHashMap<>();

    public void add(
            String sessionId,
            String message
    ) {

        sessionMemory
                .computeIfAbsent(
                        sessionId,
                        k -> new ArrayList<>()
                )
                .add(message);
    }

    public List<String> get(
            String sessionId
    ) {

        return sessionMemory.getOrDefault(
                sessionId,
                Collections.emptyList()
        );
    }
}