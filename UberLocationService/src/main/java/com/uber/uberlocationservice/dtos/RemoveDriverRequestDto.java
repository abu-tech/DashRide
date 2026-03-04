package com.uber.uberlocationservice.dtos;


import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RemoveDriverRequestDto {
    String driverId;
}
