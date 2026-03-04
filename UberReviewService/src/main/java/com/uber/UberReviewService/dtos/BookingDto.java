package com.uber.UberReviewService.dtos;

import lombok.*;
import java.util.Date;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookingDto {
    private Long id;
    private String bookingStatus;
    private Date startTime;
    private Date endTime;
    private Long totalDistance;
    private Long driverId;
    private Long passengerId;
}
