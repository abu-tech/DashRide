package com.uber.uberlocationservice.services;

import com.uber.uberlocationservice.dtos.DriverLocationDto;
import com.uber.uberlocationservice.dtos.NearbyDriversRequestDto;
import com.uber.uberlocationservice.dtos.RemoveDriverRequestDto;

import java.util.List;

public interface ILocationService {
    Boolean saveDriverLocation(DriverLocationDto driverLocation);

    List<DriverLocationDto> getNearByDrivers(NearbyDriversRequestDto nearbyDriversRequestDto);

    Boolean removeDriverLocation(RemoveDriverRequestDto removeDriverRequestDto);
}
