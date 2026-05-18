package com.ai.trainingbot.repository;


import com.ai.trainingbot.entity.QuizQuestion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizQuestionRepository
        extends JpaRepository<QuizQuestion, Long> {

        }
