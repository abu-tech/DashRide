package com.uber.UberAuthService.services.impl;

import com.uber.UberAuthService.dtos.AuthRequestDto;
import com.uber.UberAuthService.dtos.PassengerDto;
import com.uber.UberAuthService.dtos.PassengerSignupRequestDto;
import com.uber.UberAuthService.exceptions.InternalServerException;
import com.uber.UberAuthService.exceptions.ResourceNotFoundException;
import com.uber.UberAuthService.mappers.PassengerMapper;
import com.uber.UberAuthService.repositories.PassengerRepository;
import com.uber.UberAuthService.repositories.RefreshTokenRepository;
import com.uber.UberAuthService.services.IAuthService;
import com.uber.UberAuthService.services.IJwtService;
import com.uber.uberentityservice.entities.Passenger;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthServiceImpl implements IAuthService {
    private final PassengerMapper passengerMapper;
    private final PassengerRepository passengerRepository;
    private final AuthenticationManager authenticationManager;
    private final IJwtService jwtService;
    private final RefreshTokenRepository refreshTokenRepository;


    AuthServiceImpl(PassengerRepository passengerRepository, PassengerMapper passengerMapper, AuthenticationManager authenticationManager, IJwtService jwtService, RefreshTokenRepository refreshTokenRepository) {
        this.passengerRepository = passengerRepository;
        this.passengerMapper = passengerMapper;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.refreshTokenRepository = refreshTokenRepository;
    }

    @Override
    public PassengerDto signupPassenger(PassengerSignupRequestDto passengerSignupRequestDto) {
       try {
           //This mapper will hash the password too by using bcryptEncoder that we have configured
           Passenger passenger = passengerMapper.passengerSignupRequestDtotoPassenger(passengerSignupRequestDto);

           Passenger savedPassenger = passengerRepository.save(passenger);

           return passengerMapper.PassengerToPassengerDto(savedPassenger);
       } catch (Exception e) {
           throw new InternalServerException("Signup Failed");
       }
    }

    @Override
    public String signinPassenger(AuthRequestDto authRequestDto) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authRequestDto.getEmail(), authRequestDto.getPassword()));
        if(authentication.isAuthenticated()) {
            return jwtService.generateToken(authRequestDto.getEmail());
        } else {
            throw new AuthenticationException("Authentication failed") {};
        }
    }

    @Override
    @Transactional
    public void signOut(String accessToken) {
        try {
            // Get current user's email from security context
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String userEmail = null;

            if (authentication != null && authentication.isAuthenticated() && !authentication.getPrincipal().equals("anonymousUser")) {
                UserDetails userDetails = (UserDetails) authentication.getPrincipal();
                userEmail = userDetails.getUsername();
            }

            if (userEmail == null || !userEmail.equals(jwtService.extractEmail(accessToken))) {
                throw new SecurityException("Invalid access token or expired");
            }

            Passenger passenger = passengerRepository.findPassengerByEmail(userEmail)
                    .orElseThrow(() -> new ResourceNotFoundException("User not found with email"));

            refreshTokenRepository.deleteByPassengerId(passenger.getId());

            // Clear security context
            SecurityContextHolder.clearContext();
        } catch (Exception e) {
            throw new InternalServerException("Signout Failed");
        }
    }
}
