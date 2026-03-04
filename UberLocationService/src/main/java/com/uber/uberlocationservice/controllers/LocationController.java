package com.uber.uberlocationservice.controllers;

import com.uber.uberlocationservice.dtos.DriverLocationDto;
import com.uber.uberlocationservice.dtos.NearbyDriversRequestDto;
import com.uber.uberlocationservice.dtos.RemoveDriverRequestDto;
import com.uber.uberlocationservice.services.ILocationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/location")
public class LocationController {
    private final ILocationService locationService;

    LocationController(ILocationService locationService) {
        this.locationService = locationService;
    }

    @PostMapping("/drivers")
    public ResponseEntity<Boolean> saveDriverLocation(@RequestBody DriverLocationDto driverLocation) {
        Boolean result = locationService.saveDriverLocation(driverLocation);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @PostMapping("/drivers/nearby")
    public ResponseEntity<List<DriverLocationDto>> getNearbyDriverLocations(@RequestBody NearbyDriversRequestDto nearbyDriversRequestDto) {
        List<DriverLocationDto> result = locationService.getNearByDrivers(nearbyDriversRequestDto);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @DeleteMapping("/drivers")
    public ResponseEntity<Boolean> deleteDriverLocation(@RequestBody RemoveDriverRequestDto removeDriverRequestDto) {
        Boolean result = locationService.removeDriverLocation(removeDriverRequestDto);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }
}
