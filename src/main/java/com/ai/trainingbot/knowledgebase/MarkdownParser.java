package com.ai.trainingbot.knowledgebase;

import org.springframework.stereotype.Component;

@Component
public class MarkdownParser {

    public String clean(String markdown) {

        return markdown
                .replaceAll("#", "")
                .replaceAll("\\*", "")
                .replaceAll("```", "");
    }
}