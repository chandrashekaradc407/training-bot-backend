package com.ai.trainingbot.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.experimental.UtilityClass;

@UtilityClass
public class JsonUtils {

    private static final ObjectMapper mapper =
            new ObjectMapper();

    public static String toJson(
            Object object
    ) {

        try {

            return mapper.writeValueAsString(
                    object
            );

        } catch (Exception ex) {

            throw new RuntimeException(ex);
        }
    }

    public static <T> T fromJson(
            String json,
            Class<T> clazz
    ) {

        try {

            return mapper.readValue(
                    json,
                    clazz
            );

        } catch (Exception ex) {

            throw new RuntimeException(ex);
        }
    }
}