package com.uber.uberlocationservice.services.impl;

import com.uber.uberlocationservice.dtos.DriverLocationDto;
import org.springframework.data.geo.*;
import org.springframework.data.redis.connection.RedisGeoCommands;
import org.springframework.data.redis.core.GeoOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


/*
    This Service deals with redis geo operations
 */
@Service
public class RedisGeoOpsService {
    private final GeoOperations<String, String> geoOperations;

    public RedisGeoOpsService(RedisTemplate<String, String> redisTemplate) {
        this.geoOperations = redisTemplate.opsForGeo();
    }

    public void saveDriverLocation(String driverId, Double latitude, Double longitude) {
        geoOperations.add("drivers",
                new Point(latitude, longitude),
                driverId
        );
    }

    public void removeDriverLocation(String driverId) {
        geoOperations.remove("drivers", driverId);
    }

    public List<DriverLocationDto> findNearbyDrivers(Double latitude, Double longitude, Double searchRadius) {
        Distance radius = new Distance(searchRadius, Metrics.KILOMETERS);
        Circle within = new Circle(new Point(latitude, longitude), radius);

        GeoResults<RedisGeoCommands.GeoLocation<String>> results = geoOperations.radius("drivers", within);
        List<DriverLocationDto> nearbyDrivers = new ArrayList<>();

        for(GeoResult<RedisGeoCommands.GeoLocation<String>> result : results) {
            Point point = geoOperations.position("drivers", result.getContent().getName()).get(0);
            DriverLocationDto driverLocation = DriverLocationDto.builder()
                    .driverId(result.getContent().getName())
                    .latitude(point.getX())
                    .longitude(point.getY())
                    .build();
            nearbyDrivers.add(driverLocation);
        }

        return nearbyDrivers;
    }
}
