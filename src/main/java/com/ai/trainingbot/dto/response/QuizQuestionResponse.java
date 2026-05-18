package com.ai.trainingbot.dto.response;

import com.ai.trainingbot.entity.Quiz;
import com.ai.trainingbot.entity.QuizOption;
import com.ai.trainingbot.entity.QuizQuestion;
import com.ai.trainingbot.quiz.QuestionType;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class QuizQuestionResponse {
    private Long id;
    private String question;
    private QuestionType questionType;
    private Integer marks;
    private Integer weightage;
    private String correctAnswer;
    private List<QuizOptionResponse> options;

    public static QuizQuestionResponse toResponse(QuizQuestion question) {
        return QuizQuestionResponse.builder()
                .id(question.getId())
                .question(question.getQuestion())
                .questionType(question.getQuestionType())
                .marks(question.getMarks())
                .weightage(question.getWeightage())
                .correctAnswer(question.getCorrectAnswer())
                .options(question.getOptions().stream().map(QuizOptionResponse::toResponse).toList())
                .build();
    }
}
