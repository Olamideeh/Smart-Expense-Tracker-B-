package com.olamide.smartexpensetracker.mapper;

import com.olamide.smartexpensetracker.dto.UserResponseDto;
import com.olamide.smartexpensetracker.entity.User;

public interface UserMapper {

    public static UserResponseDto toResponse(User user) {

        UserResponseDto response = new UserResponseDto();

        response.setId(user.getId());
        response.setFullName(user.getFullName());
        response.setEmail(user.getEmail());

        return response;
    }
}