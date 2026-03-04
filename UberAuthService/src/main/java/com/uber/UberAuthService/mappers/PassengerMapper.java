package com.uber.UberAuthService.mappers;

import com.uber.UberAuthService.dtos.PassengerDto;
import com.uber.UberAuthService.dtos.PassengerSignupRequestDto;
import com.uber.uberentityservice.entities.Passenger;

public interface PassengerMapper {

    public Passenger passengerSignupRequestDtotoPassenger(PassengerSignupRequestDto passengerDto);

    public PassengerDto PassengerToPassengerDto(Passenger passenger);
}
