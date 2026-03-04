package com.uber.UberAuthService.mappers.impl;

import com.uber.UberAuthService.dtos.PassengerDto;
import com.uber.UberAuthService.dtos.PassengerSignupRequestDto;
import com.uber.UberAuthService.mappers.PassengerMapper;
import com.uber.uberentityservice.entities.Passenger;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class PassengerMapperImpl implements PassengerMapper {
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    PassengerMapperImpl(BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    @Override
    public Passenger passengerSignupRequestDtotoPassenger(PassengerSignupRequestDto passengerDto) {
        return Passenger
                .builder()
                .name(passengerDto.getName())
                .email(passengerDto.getEmail())
                .password(bCryptPasswordEncoder.encode(passengerDto.getPassword()))  //hashing the password
                .phoneNumber(passengerDto.getPhoneNumber())
                .build();
    }

    @Override
    public PassengerDto PassengerToPassengerDto(Passenger passenger) {
        return PassengerDto
                .builder()
                .id(passenger.getId())
                .name(passenger.getName())
                .email(passenger.getEmail())
                .password(passenger.getPassword())
                .phoneNumber(passenger.getPhoneNumber())
                .build();
    }
}
