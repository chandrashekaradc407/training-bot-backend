package com.ai.trainingbot.ai.rag;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CitationBuilder {

    public String citations(
            List<SearchResult> results
    ) {

        StringBuilder builder =
                new StringBuilder();

        builder.append("\n\nSources:\n");

        results.stream()
                .limit(3)
                .forEach(r ->
                        builder.append("- ")
                                .append(r.article())
                                .append("\n")
                );

        return builder.toString();
    }
}