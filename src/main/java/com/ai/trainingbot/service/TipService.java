package com.ai.trainingbot.service;

import com.ai.trainingbot.entity.Tip;
import com.ai.trainingbot.repository.TipRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class TipService {

    private final TipRepository repository;

    public Tip random(String language) {

        List<Tip> tips =
                repository.findByLanguage(language);

        if (tips.isEmpty()) {
            throw new RuntimeException("No tips found");
        }

        return tips.get(
                new Random().nextInt(tips.size())
        );
    }
}