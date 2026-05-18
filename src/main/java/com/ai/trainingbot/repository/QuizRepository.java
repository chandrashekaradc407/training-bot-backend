package com.ai.trainingbot.repository;

import com.ai.trainingbot.entity.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizRepository
        extends JpaRepository<Quiz, Long> {
}