package com.ai.trainingbot.mapper;

import com.ai.trainingbot.dto.response.UserResponse;
import com.ai.trainingbot.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserResponse toResponse(
            User user
    ) {

        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .preferredLanguage(
                        user.getPreferredLanguage()
                                .name()
                )
                .build();
    }
}