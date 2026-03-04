package com.uber.UberAuthService.services.impl;

import com.uber.UberAuthService.exceptions.InternalServerException;
import com.uber.UberAuthService.exceptions.ResourceNotFoundException;
import com.uber.UberAuthService.repositories.PassengerRepository;
import com.uber.UberAuthService.repositories.RefreshTokenRepository;
import com.uber.UberAuthService.services.IJwtService;
import com.uber.UberAuthService.services.IRefreshTokenService;
import com.uber.uberentityservice.entities.Passenger;
import com.uber.uberentityservice.entities.RefreshToken;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@Slf4j
public class RefreshTokenServiceImpl implements IRefreshTokenService {
    @Value("${refreshToken.expiry}")
    private Long refreshTokenDuration;

    private final RefreshTokenRepository refreshTokenRepository;
    private final PassengerRepository passengerRepository;
    private final IJwtService jwtService;

    RefreshTokenServiceImpl(RefreshTokenRepository refreshTokenRepository, PassengerRepository passengerRepository, IJwtService jwtService) {
        this.refreshTokenRepository = refreshTokenRepository;
        this.passengerRepository = passengerRepository;
        this.jwtService = jwtService;
    }

    @Transactional
    @Override
    public String createRefreshToken(String email) {
        try {
            Passenger passenger = passengerRepository.findPassengerByEmail(email)
                    .orElseThrow(() -> new ResourceNotFoundException("Passenger not found"));

            // First, delete any existing refresh tokens for this user
            refreshTokenRepository.deleteByPassengerId(passenger.getId());

            RefreshToken refreshToken = RefreshToken.builder()
                    .token(UUID.randomUUID().toString())
                    .passenger(passenger)
                    .expiryDate(Instant.now().plusSeconds(refreshTokenDuration))
                    .build();
            refreshTokenRepository.save(refreshToken);

            return refreshToken.getToken();
        } catch (Exception ex) {
            log.error(ex.getMessage());
            throw new InternalServerException("Refresh token creation failed");
        }
    }

    @Override
    public boolean validateRefreshToken(String token) {
        try {
            RefreshToken refreshToken = refreshTokenRepository.findByToken(token)
                    .orElseThrow(() -> new ResourceNotFoundException("Refresh token not found"));

            return Instant.now().isBefore(refreshToken.getExpiryDate());
        } catch (Exception ex) {
            log.error(ex.getMessage());
            throw new InternalServerException("Refresh token validation failed");
        }
    }

    @Override
    @Transactional
    public boolean deleteRefreshToken(String token) {
        try {
            RefreshToken refreshToken = refreshTokenRepository.findByToken(token)
                    .orElseThrow(() -> new ResourceNotFoundException("Refresh token not found or expired"));

            refreshTokenRepository.deleteByToken(refreshToken.getToken());

            return true;
        } catch (Exception ex) {
            log.error(ex.getMessage());
            throw new InternalServerException("Refresh token deletion failed");
        }
    }

    @Override
    public String regenerateAccessToken(String refreshToken) {
        RefreshToken refreshTokenEntity = refreshTokenRepository.findByToken(refreshToken)
                .orElseThrow(() -> new ResourceNotFoundException("Refresh token not found or expired"));

        return jwtService.generateToken(refreshTokenEntity.getPassenger().getEmail());
    }
}
