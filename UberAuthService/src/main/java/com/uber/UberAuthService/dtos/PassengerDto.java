package com.uber.UberAuthService.dtos;


import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PassengerDto {

    private Long id;

    private String name;

    private String email;

    private String password; // encrypted password

    private String phoneNumber;
}

