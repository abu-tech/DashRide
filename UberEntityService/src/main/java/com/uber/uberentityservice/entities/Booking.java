package com.uber.uberentityservice.entities;

import com.uber.uberentityservice.constants.BookingStatus;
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

    @OneToOne
    private ExactLocation startLocation;

    @OneToOne
    private ExactLocation endLocation;

    @ManyToOne
    @JoinColumn(nullable = false)
    private Driver driver;

    @ManyToOne
    @JoinColumn(nullable = false)
    private Passenger passenger;
}