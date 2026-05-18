package com.ai.trainingbot.dto.response;

import com.ai.trainingbot.entity.QuizAnswer;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class QuizAnswerResponse {
    private Long id;
    private String answer;

    private Integer score;

    private Boolean correct;
    private QuizAttemptResponse attempt;
    private QuizQuestionResponse question;

    public static QuizAnswerResponse toResponse(QuizAnswer quizAnswer) {
        return QuizAnswerResponse.builder()
                .id(quizAnswer.getId())
                .answer(quizAnswer.getAnswer())
                .score(quizAnswer.getScore())
                .correct(quizAnswer.getCorrect())
                .attempt(QuizAttemptResponse.toResponse(quizAnswer.getAttempt()))
                .question(QuizQuestionResponse.toResponse(quizAnswer.getQuestion()))
                .build();
    }
}
