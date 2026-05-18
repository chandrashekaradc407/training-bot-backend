package com.ai.trainingbot.ai.rag;

import com.ai.trainingbot.ai.prompt.MultilingualPromptService;
import com.ai.trainingbot.dto.request.ChatRequest;
import com.ai.trainingbot.dto.response.ChatResponse;
import com.ai.trainingbot.entity.User;
import com.ai.trainingbot.enums.Language;
import dev.langchain4j.model.chat.ChatLanguageModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class RetrievalService {

    private final HybridSearchService searchService;
    private final MultilingualPromptService promptService;
    private final ChatLanguageModel model;

    public Mono<ChatResponse> answer(
            ChatRequest request,
            User user
    ) {
        Language language = user.getPreferredLanguage();
        if (StringUtils.hasText(request.getLanguage()) && Language.fromString(request.getLanguage()) != null) {
            language = Language.fromString(request.getLanguage());
        }else {
           language = user.getPreferredLanguage();
        }
        if(language == null){
            language = Language.ENGLISH;
        }

        var results =
                searchService.search(request.getMessage());

        String context =
                results.stream()
                        .map(SearchResult::content)
                        .limit(5)
                        .reduce("", String::concat);

        String prompt =
                promptService.buildPrompt(
                        request.getMessage(),
                        context,
                        language
                );

        String response =
                model.generate(prompt);

        return Mono.just(
                ChatResponse.builder()
                        .response(response)
                        .source("RAG")
                        .language(
                                language.name()
                        )
                        .build()
        );
    }
}