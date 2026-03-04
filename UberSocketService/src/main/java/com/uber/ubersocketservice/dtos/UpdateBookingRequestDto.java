package com.uber.ubersocketservice.dtos;

import com.uber.uberentityservice.constants.BookingStatus;
import lombok.*;

import java.util.Optional;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class UpdateBookingRequestDto {

    private BookingStatus status;

    private Optional<Long> driverId;
}

