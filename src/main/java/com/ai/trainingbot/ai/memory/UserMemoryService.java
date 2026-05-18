package com.ai.trainingbot.ai.memory;

import com.ai.trainingbot.entity.User;
import org.springframework.stereotype.Service;

@Service
public class UserMemoryService {

    public String summarize(User user) {

        return """
                Preferred Language: %s
                Strengths: %s
                Weaknesses: %s
                """.formatted(
                user.getPreferredLanguage(),
                user.getStrengths(),
                user.getWeaknesses()
        );
    }
}