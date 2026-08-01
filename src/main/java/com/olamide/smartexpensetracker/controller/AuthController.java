package com.olamide.smartexpensetracker.controller;

import com.olamide.smartexpensetracker.dto.AuthenticationResponseDto;
import com.olamide.smartexpensetracker.dto.LoginRequestDto;
import com.olamide.smartexpensetracker.dto.UserRequestDto;
import com.olamide.smartexpensetracker.dto.UserResponseDto;
import com.olamide.smartexpensetracker.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public UserResponseDto register(
            @Valid @RequestBody UserRequestDto request
    ) {
        return userService.register(request);
    }

    @PostMapping("/login")
    public AuthenticationResponseDto login(
            @Valid @RequestBody LoginRequestDto request
    ) {
        return userService.login(request);
    }
}