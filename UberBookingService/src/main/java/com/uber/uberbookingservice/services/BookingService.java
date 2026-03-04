package com.uber.uberbookingservice.services;

import com.uber.uberbookingservice.dtos.CreateBookingDto;
import com.uber.uberbookingservice.dtos.CreateBookingResponseDto;
import com.uber.uberbookingservice.dtos.UpdateBookingRequestDto;
import com.uber.uberbookingservice.dtos.UpdateBookingResponseDto;

public interface BookingService {
    CreateBookingResponseDto createBooking(CreateBookingDto bookingDetails);

    UpdateBookingResponseDto updateBooking(UpdateBookingRequestDto bookingRequestDto, Long bookingId);
}
