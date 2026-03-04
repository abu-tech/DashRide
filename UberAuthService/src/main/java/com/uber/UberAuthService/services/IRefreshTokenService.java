package com.uber.UberAuthService.services;

public interface IRefreshTokenService {
    public String createRefreshToken(String email);

    public boolean validateRefreshToken(String refreshToken);

    public boolean deleteRefreshToken(String refreshToken);

    public String regenerateAccessToken(String refreshToken);
}
