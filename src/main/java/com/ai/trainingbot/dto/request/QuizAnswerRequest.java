package com.ai.trainingbot.dto.request;

import lombok.Data;

@Data
public class QuizAnswerRequest {

    private Long attemptId;

    private Long questionId;

    private String answer;
}