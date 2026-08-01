package com.olamide.smartexpensetracker.security;

import com.olamide.smartexpensetracker.entity.User;

public interface JwtService {

    String generateToken(User user);

    String extractUsername(String token);

    boolean isTokenValid(String token, User user);
}