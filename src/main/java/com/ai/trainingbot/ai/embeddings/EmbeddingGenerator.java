package com.ai.trainingbot.ai.embeddings;

import dev.langchain4j.model.embedding.EmbeddingModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EmbeddingGenerator {

    private final EmbeddingModel embeddingModel;

    public float[] generate(
            String text
    ) {

        return embeddingModel
                .embed(text)
                .content()
                .vector();
    }
}