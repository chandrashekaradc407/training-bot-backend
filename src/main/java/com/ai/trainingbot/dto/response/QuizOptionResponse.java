package com.ai.trainingbot.dto.response;

import com.ai.trainingbot.entity.QuizOption;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class QuizOptionResponse {
    private Long id;
    private String optionLabel;
    private Boolean correct;

    public static QuizOptionResponse toResponse(QuizOption quizOption) {
        return QuizOptionResponse.builder()
                .id(quizOption.getId())
                .optionLabel(quizOption.getOptionLabel())
                .correct(quizOption.getCorrect())
                .build();
    }
}
