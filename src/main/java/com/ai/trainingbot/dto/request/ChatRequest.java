package com.ai.trainingbot.dto.request;

import lombok.Data;

@Data
public class ChatRequest {

    private String sessionId;
    private String message;
    private String language;

    public ChatRequest(String sessionId, String message) {
        this.sessionId = sessionId;
        this.message = message;
    }
}