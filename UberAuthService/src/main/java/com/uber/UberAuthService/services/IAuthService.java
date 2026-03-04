package com.uber.UberAuthService.services;

import com.uber.UberAuthService.dtos.AuthRequestDto;
import com.uber.UberAuthService.dtos.PassengerDto;
import com.uber.UberAuthService.dtos.PassengerSignupRequestDto;

public interface IAuthService {
    public PassengerDto signupPassenger(PassengerSignupRequestDto passengerSignupRequestDto);

    public String signinPassenger(AuthRequestDto authRequestDto);

    public void signOut(String accessToken);
}
