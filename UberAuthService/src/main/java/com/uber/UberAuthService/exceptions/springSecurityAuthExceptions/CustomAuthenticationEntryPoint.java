package com.uber.UberAuthService.exceptions.springSecurityAuthExceptions;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.uber.UberAuthService.dtos.ErrorResponseDto;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Date;

@Component
@Slf4j
public class CustomAuthenticationEntryPoint implements AuthenticationEntryPoint {
    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException {
        ErrorResponseDto errorResponse = ErrorResponseDto.builder()
                .errorMessage("Unauthorized: Authentication failed")
                .statusCode(HttpStatus.UNAUTHORIZED.toString())
                .timestamp(new Date())
                .path(request.getRequestURI())
                .build();

        log.error(authException.getMessage());
        response.setStatus(HttpStatus.UNAUTHORIZED.value());
        response.setContentType("application/json");
        response.getWriter().write(new ObjectMapper().writeValueAsString(errorResponse));
    }
}
