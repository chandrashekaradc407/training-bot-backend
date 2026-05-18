package com.ai.trainingbot.util;

import com.ai.trainingbot.enums.Language;
import lombok.experimental.UtilityClass;

@UtilityClass
public class LanguageUtils {

    public static String label(
            Language language
    ) {

        return switch (language) {

            case ENGLISH -> "English";

            case HINDI -> "Hindi";

            case KANNADA -> "Kannada";
        };
    }
}