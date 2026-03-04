package com.uber.UberAuthService.services;

import java.util.Map;

public interface IJwtService {

    public String generateToken(Map<String, Object> payload, String email);

    public String generateToken(String email);

    public String extractEmail(String token);

    public Boolean validateToken(String token, String email);
}

