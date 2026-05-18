package com.ai.trainingbot.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "quizzes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Quiz {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    private String language;

    private Integer totalMarks;

    private Integer passingMarks;

    private Boolean adaptive;

    private LocalDateTime createdDate;

    @OneToMany(mappedBy = "quiz",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY)
    private List<QuizQuestion> questions;
}