package com.uber.uberlocationservice.services.impl;

import com.uber.uberlocationservice.dtos.DriverLocationDto;
import com.uber.uberlocationservice.dtos.NearbyDriversRequestDto;
import com.uber.uberlocationservice.dtos.RemoveDriverRequestDto;
import com.uber.uberlocationservice.services.ILocationService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service  
public class LocationServiceImpl implements ILocationService {
    private final RedisGeoOpsService redisGeoOpsService;

    LocationServiceImpl(RedisGeoOpsService redisGeoOpsService) {
        this.redisGeoOpsService = redisGeoOpsService;
    }

    @Override
    public Boolean saveDriverLocation(DriverLocationDto driverLocation) {
        try {
            redisGeoOpsService.saveDriverLocation(driverLocation.getDriverId(), driverLocation.getLatitude(), driverLocation.getLongitude());
            return true;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<DriverLocationDto> getNearByDrivers(NearbyDriversRequestDto nearbyDriversRequestDto) {
        try {
            return redisGeoOpsService.findNearbyDrivers(nearbyDriversRequestDto.getLatitude(), nearbyDriversRequestDto.getLongitude(), nearbyDriversRequestDto.getRadius());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Boolean removeDriverLocation(RemoveDriverRequestDto removeDriverRequestDto) {
        try {
            redisGeoOpsService.removeDriverLocation(removeDriverRequestDto.getDriverId());
            return true;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
