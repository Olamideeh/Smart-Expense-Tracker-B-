package com.olamide.smartexpensetracker.service;

import com.olamide.smartexpensetracker.dto.AuthenticationResponseDto;
import com.olamide.smartexpensetracker.dto.LoginRequestDto;
import com.olamide.smartexpensetracker.dto.UserRequestDto;
import com.olamide.smartexpensetracker.dto.UserResponseDto;

public interface UserService {

    UserResponseDto register(UserRequestDto request);

    AuthenticationResponseDto login(LoginRequestDto request);
}