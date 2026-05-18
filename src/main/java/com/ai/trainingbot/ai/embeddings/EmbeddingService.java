package com.ai.trainingbot.ai.embeddings;

import com.ai.trainingbot.ai.rag.VectorStoreService;
import dev.langchain4j.model.embedding.EmbeddingModel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmbeddingService {

    private final EmbeddingModel embeddingModel;
    private final VectorStoreService vectorStoreService;

    public float[] generate(String text) {

        return embeddingModel
                .embed(text)
                .content()
                .vector();
    }

    /**
     * Store chunk embeddings into pgvector
     */
    public void storeEmbeddings(
            String articleName,
            List<String> chunks
    ) {

        for (String chunk : chunks) {

            float[] vector = generate(chunk);

            vectorStoreService.save(
                    articleName,
                    chunk,
                    vector
            );
        }

        log.info(
                "Stored embeddings for article {}",
                articleName
        );
    }
}