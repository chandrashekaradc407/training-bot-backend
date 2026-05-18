package com.ai.trainingbot.dto.response;

import com.ai.trainingbot.entity.Quiz;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Data
@Builder
public class QuizResponse {

    private Long id;
    private String title;
    private String description;
    private String language;
    private Integer totalMarks;
    private Integer passingMarks;
    private Boolean adaptive;
    private LocalDateTime createdDate;
    private List<QuizQuestionResponse> questions;

    public static QuizResponse toResponse(Quiz quiz) {
        return QuizResponse.builder()
                .id(quiz.getId())
                .title(quiz.getTitle())
                .description(quiz.getDescription())
                .language(quiz.getLanguage())
                .totalMarks(quiz.getTotalMarks())
                .passingMarks(quiz.getPassingMarks())
                .adaptive(quiz.getAdaptive())
                .createdDate(quiz.getCreatedDate())
                .questions(quiz.getQuestions().stream().map(QuizQuestionResponse::toResponse).collect(Collectors.toList()))
                .build();
    }
}
