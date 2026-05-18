package com.ai.trainingbot.validator;

import org.springframework.util.StringUtils;

public final class ValidationUtils {

    private ValidationUtils() {}

    public static void require(
            String value,
            String field
    ) {

        if (!StringUtils.hasText(value)) {

            throw new IllegalArgumentException(
                    field + " is required"
            );
        }
    }
}