package com.ai.trainingbot.ai.orchestrator;

import com.ai.trainingbot.enums.Language;
import org.springframework.stereotype.Service;

@Service
public class LanguageDetector {

    public Language detect(String text) {

        if (text.matches(".*[\\u0900-\\u097F]+.*")) {
            return Language.HINDI;
        }

        if (text.matches(".*[\\u0C80-\\u0CFF]+.*")) {
            return Language.KANNADA;
        }

        return Language.ENGLISH;
    }
}