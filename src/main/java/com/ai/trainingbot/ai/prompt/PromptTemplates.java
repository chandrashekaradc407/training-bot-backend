package com.ai.trainingbot.ai.prompt;

public final class PromptTemplates {

    private PromptTemplates() {}

    public static final String SYSTEM_PROMPT = """
            You are an enterprise AI training assistant.
            
            Rules:
            1. Answer professionally
            2. Use retrieved context
            3. Do not hallucinate
            4. If answer unknown say clearly
            5. Support multilingual conversations
            """;

    public static final String QUIZ_EVALUATION = """
            Evaluate the answer professionally.
            
            Question:
            %s
            
            Expected:
            %s
            
            Actual:
            %s
            """;

    public static final String RECOMMENDATION_PROMPT = """
            Based on user weaknesses generate learning recommendations.
            
            Weaknesses:
            %s
            """;

    public static final String CHAT_PROMPT = """
            Context:
            %s
            
            User Question:
            %s
            """;
}