package com.ai.trainingbot.ai.rag;

import com.ai.trainingbot.entity.KnowledgeEmbedding;
import com.ai.trainingbot.repository.KnowledgeEmbeddingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VectorStoreService {

    private final KnowledgeEmbeddingRepository repository;

    public void save(
            String article,
            String content,
            float[] vector
    ) {

        KnowledgeEmbedding embedding =
                KnowledgeEmbedding.builder()
                        .articleName(article)
                        .content(content)
                        .embedding(convert(vector))
                        .build();

        repository.save(embedding);
    }

    public List<SearchResult> semanticSearch(
            String query
    ) {

        return repository.semanticSearch(query)
                .stream()
                .map(e ->
                        SearchResult.builder()
                                .id(e.getId().toString())
                                .article(e.getArticleName())
                                .content(e.getContent())
                                .score(0.95)
                                .build()
                )
                .toList();
    }

    public List<SearchResult> keywordSearch(
            String query
    ) {

        return repository
                .findByContentContainingIgnoreCase(query)
                .stream()
                .map(e ->
                        SearchResult.builder()
                                .id(e.getId().toString())
                                .article(e.getArticleName())
                                .content(e.getContent())
                                .score(0.80)
                                .build()
                )
                .toList();
    }

    private String convert(float[] vector) {

        StringBuilder builder = new StringBuilder("[");

        for (int i = 0; i < vector.length; i++) {

            builder.append(vector[i]);

            if (i < vector.length - 1) {
                builder.append(",");
            }
        }

        builder.append("]");

        return builder.toString();
    }

}