package com.ai.trainingbot.ai.prompt;

import com.ai.trainingbot.enums.Language;
import org.springframework.stereotype.Service;

@Service
public class MultilingualPromptService {

    public String buildPrompt(
            String query,
            String context,
            Language language
    ) {

        return switch (language) {

            case HINDI -> """
                    आप एक बुद्धिमान प्रशिक्षण सहायक हैं।
                    नीचे दिए गए संदर्भ का उपयोग करें।
                    %s

                    प्रश्न:
                    %s
                    """.formatted(context, query);

            case KANNADA -> """
                    ನೀವು ಬುದ್ಧಿವಂತ ತರಬೇತಿ ಸಹಾಯಕರು.
                    ಕೆಳಗಿನ ಮಾಹಿತಿಯನ್ನು ಬಳಸಿ.
                    %s

                    ಪ್ರಶ್ನೆ:
                    %s
                    """.formatted(context, query);

            default -> """
                    You are an intelligent training assistant.

                    Context:
                    %s

                    Question:
                    %s
                    """.formatted(context, query);
        };
    }
}
