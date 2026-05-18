package com.ai.trainingbot.repository;

import com.ai.trainingbot.entity.Tip;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TipRepository
        extends JpaRepository<Tip, Long> {

    List<Tip> findByLanguage(String language);
}