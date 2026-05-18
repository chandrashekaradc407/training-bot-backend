package com.ai.trainingbot.repository;

import com.ai.trainingbot.entity.KnowledgeEmbedding;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface KnowledgeEmbeddingRepository
        extends JpaRepository<KnowledgeEmbedding, Long> {

    List<KnowledgeEmbedding>
    findByContentContainingIgnoreCase(String query);

    @Query(value = """
            SELECT *
            FROM knowledge_embeddings
            LIMIT 5
            """,
            nativeQuery = true)
    List<KnowledgeEmbedding> semanticSearch(
            @Param("query") String query
    );
}