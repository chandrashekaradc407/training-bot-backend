package com.ai.trainingbot.ai.rag;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class HybridSearchService {

    private final VectorStoreService vectorStoreService;

    public List<SearchResult> search(String query) {

        List<SearchResult> semantic =
                vectorStoreService.semanticSearch(query);

        List<SearchResult> keyword =
                vectorStoreService.keywordSearch(query);

        return mergeResults(semantic, keyword);
    }

    private List<SearchResult> mergeResults(
            List<SearchResult> semantic,
            List<SearchResult> keyword
    ) {

        Map<String, SearchResult> combined = new HashMap<>();

        semantic.forEach(r -> combined.put(r.id(), r));

        keyword.forEach(r ->
                combined.merge(
                        r.id(),
                        r,
                        (a, b) -> a.score() > b.score() ? a : b
                )
        );

        return combined.values()
                .stream()
                .sorted(Comparator.comparing(SearchResult::score)
                        .reversed())
                .toList();
    }
}