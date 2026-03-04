package com.uber.UberReviewService.mappers.impl;

import com.uber.UberReviewService.dtos.BookingDto;
import com.uber.UberReviewService.entities.Booking;
import com.uber.UberReviewService.mappers.BookingMapper;
import org.springframework.stereotype.Component;

@Component
public class BookingMapperImpl implements BookingMapper {

    @Override
    public BookingDto toBookingDto(Booking booking) {
        return BookingDto
                .builder()
                .id(booking.getId())
                .bookingStatus(booking.getBookingStatus().toString())
                .startTime(booking.getStartTime())
                .endTime(booking.getEndTime())
                .totalDistance(booking.getTotalDistance())
                .driverId(booking.getDriver().getId())
                .passengerId(booking.getPassenger().getId())
                .build();
    }
}
