package com.ai.trainingbot.repository;

import com.ai.trainingbot.entity.KnowledgeArticle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KnowledgeArticleRepository
        extends JpaRepository<KnowledgeArticle, Long> {
}