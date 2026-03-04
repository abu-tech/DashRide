package com.uber.UberReviewService.entities;

import com.uber.UberReviewService.Constants.BookingStatus;
import jakarta.persistence.*;
import lombok.*;
import java.util.Date;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Booking extends BaseModel{
    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus bookingStatus;

    @Temporal(value = TemporalType.TIMESTAMP)
    @Column(nullable = false)
    private Date startTime;

    @Temporal(value = TemporalType.TIMESTAMP)
    private Date endTime;

    private Long totalDistance;

    @ManyToOne
    private Driver driver;

    @ManyToOne
    private Passenger passenger;
}