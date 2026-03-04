package com.uber.uberbookingservice.repositories;

import com.uber.uberentityservice.entities.Driver;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DriverRepository extends JpaRepository<Driver, Long> {
}
