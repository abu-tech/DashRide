package com.uber.UberAuthService.controllers;

import com.uber.UberAuthService.dtos.AuthRequestDto;
import com.uber.UberAuthService.dtos.AuthResponseDto;
import com.uber.UberAuthService.dtos.PassengerDto;
import com.uber.UberAuthService.dtos.PassengerSignupRequestDto;
import com.uber.UberAuthService.services.IAuthService;
import com.uber.UberAuthService.services.IRefreshTokenService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    @Value("${authToken.expiry}")
    private Long authTokenDuration;
    @Value("${refreshToken.expiry}")
    private Long refreshTokenDuration;

    private final IRefreshTokenService refreshTokenService;
    private final IAuthService authService;

    public AuthController(IAuthService authService, IRefreshTokenService refreshTokenService) {
        this.authService = authService;
        this.refreshTokenService = refreshTokenService;
    }

    @PostMapping("/signup/passenger")
    public ResponseEntity<PassengerDto> signupPassenger(@Valid @RequestBody PassengerSignupRequestDto passengerSignupRequestDto) {
        PassengerDto response = authService.signupPassenger(passengerSignupRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/signin/passenger")
    public ResponseEntity<AuthResponseDto> signinPassenger(@Valid @RequestBody AuthRequestDto authRequestDto, HttpServletResponse response) {
        String accessToken = authService.signinPassenger(authRequestDto);
        String refreshToken = refreshTokenService.createRefreshToken(authRequestDto.getEmail());

        // Set new access token cookie
        ResponseCookie accessTokenCookie = ResponseCookie
                .from("accessToken", accessToken)
                .httpOnly(true)
                .secure(false)    //change it to true in production
                .path("/")
                .maxAge(authTokenDuration)
                .build();
        // Set new refresh token cookie
        ResponseCookie refreshTokenCookie  = ResponseCookie
                .from("refreshToken", refreshToken)
                .httpOnly(true)
                .secure(false)    //change it to true in production
                .path("/")
                .maxAge(refreshTokenDuration)
                .build();

        response.addHeader(HttpHeaders.SET_COOKIE, accessTokenCookie.toString());
        response.addHeader(HttpHeaders.SET_COOKIE, refreshTokenCookie.toString());
        return ResponseEntity.status(HttpStatus.OK).body(AuthResponseDto.builder().success(true).build());
    }

    @PostMapping("/signout")
    public ResponseEntity<AuthResponseDto> signout(HttpServletRequest request, HttpServletResponse response) {
        String accessToken = null;
        if(request.getCookies() != null) {
            for(Cookie cookie : request.getCookies()) {
                if(cookie.getName().equals("accessToken")) {
                    accessToken = cookie.getValue();
                    break;
                }
            }
        }
        // Process signout
        authService.signOut(accessToken);

        // Clear access token cookie
        ResponseCookie accessTokenCookie = ResponseCookie
                .from("accessToken", "")
                .httpOnly(true)
                .secure(false) // Change to true in production
                .path("/")
                .maxAge(0)
                .build();

        // Clear refresh token cookie
        ResponseCookie refreshTokenCookie = ResponseCookie
                .from("refreshToken", "")
                .httpOnly(true)
                .secure(false) // Change to true in production
                .path("/")
                .maxAge(0)
                .build();

        // Add cookies to response
        response.addHeader(HttpHeaders.SET_COOKIE, accessTokenCookie.toString());
        response.addHeader(HttpHeaders.SET_COOKIE, refreshTokenCookie.toString());

        return ResponseEntity.status(HttpStatus.OK).body(AuthResponseDto.builder().success(true).build());
    }

    @GetMapping("/validate")
    public ResponseEntity<?> validate(HttpServletRequest request) {
        System.out.println("Inside validate controller");
        for(Cookie cookie: request.getCookies()) {
            System.out.println(cookie.getName() + " " + cookie.getValue());
        }
        return new ResponseEntity<>("Success", HttpStatus.OK);
    }

    @PostMapping("/refreshToken")
    public ResponseEntity<AuthResponseDto> refreshToken(HttpServletRequest request, HttpServletResponse response) {
        String refreshToken = null;
        if(request.getCookies() != null) {
            for(Cookie cookie : request.getCookies()) {
                if(cookie.getName().equals("refreshToken")) {
                    refreshToken = cookie.getValue();
                    break;
                }
            }
        }

        String newAccessToken = null;
        if(refreshTokenService.validateRefreshToken(refreshToken)) {
            newAccessToken = refreshTokenService.regenerateAccessToken(refreshToken);
        } else {
            refreshTokenService.deleteRefreshToken(refreshToken);
            throw new AuthenticationException("Authentication Expired: Sign in again") {};
        }

        // Set new access token cookie
        ResponseCookie accessTokenCookie = ResponseCookie
                .from("accessToken", newAccessToken)
                .httpOnly(true)
                .secure(false)    //change it to true in production
                .path("/")
                .maxAge(authTokenDuration)
                .build();
        response.setHeader(HttpHeaders.SET_COOKIE, accessTokenCookie.toString());
        return ResponseEntity.status(HttpStatus.OK).body(AuthResponseDto.builder().success(true).build());
    }
}

