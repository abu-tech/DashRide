package com.uber.uberbookingservice.apis;

import com.uber.uberbookingservice.dtos.DriverLocationDto;
import com.uber.uberbookingservice.dtos.NearbyDriversRequestDto;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface LocationServiceApi {

    @POST("/api/location/nearby/drivers")
    Call<DriverLocationDto[]> getNearbyDrivers(@Body NearbyDriversRequestDto requestDto);
}
