package com.ai.trainingbot.service;

import com.ai.trainingbot.entity.User;
import com.ai.trainingbot.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;

    public User findByEmail(String email) {

        return repository.findByEmail(email)
                .orElseThrow();
    }

    public User save(User user) {

        return repository.save(user);
    }
}