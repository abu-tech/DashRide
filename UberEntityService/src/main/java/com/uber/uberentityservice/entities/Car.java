package com.uber.uberentityservice.entities;

import com.uber.uberentityservice.constants.CarType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Car extends BaseModel{
    @Column(nullable = false, unique = true)
    private String plateNumber;

    @ManyToOne
    @JoinColumn(nullable = false)
    private Color color;

    @Column(nullable = false)
    private String brand;

    @Column(nullable = false)
    private String model;

    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false)
    private CarType carType;

    @OneToOne
    @JoinColumn(nullable = false, unique = true)
    private Driver driver;
}
