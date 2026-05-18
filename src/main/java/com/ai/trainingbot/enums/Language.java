package com.ai.trainingbot.enums;
public enum Language {
    ENGLISH,
    HINDI,
    KANNADA;

    public static Language fromString(String value) {
        try {
            return Language.valueOf(value.trim().toUpperCase());
        } catch (Exception e) {
            return null; // default
        }
    }
}
