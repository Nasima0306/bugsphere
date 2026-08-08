package com.bugsphere.bugsphere_backend.mapper;

import com.bugsphere.bugsphere_backend.dto.UserResponse;
import com.bugsphere.bugsphere_backend.entity.User;

public class UserMapper {

    private UserMapper() {
    }

    public static UserResponse toResponse(User user) {

        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole())
                .active(user.getActive())
                .build();
    }
}