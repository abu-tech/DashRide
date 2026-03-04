package com.uber.uberbookingservice.dtos;

import com.uber.uberentityservice.constants.BookingStatus;
import com.uber.uberentityservice.entities.Driver;
import lombok.*;

import java.util.Optional;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UpdateBookingResponseDto {

    private Long bookingId;
    private BookingStatus status;
    private Optional<Driver> driver;

}