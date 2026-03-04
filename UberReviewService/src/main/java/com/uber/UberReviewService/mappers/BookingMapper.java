package com.uber.UberReviewService.mappers;

import com.uber.UberReviewService.dtos.BookingDto;
import com.uber.UberReviewService.entities.Booking;

public interface BookingMapper {
    public BookingDto toBookingDto(Booking booking);
}
