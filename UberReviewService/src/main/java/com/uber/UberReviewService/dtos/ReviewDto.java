package com.uber.UberReviewService.dtos;

import lombok.*;

import java.util.Date;



@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReviewDto {
    private Long id;
    private String content;
    private Double rating;
    private BookingDto booking;
    private Date createdAt;
    private Date updatedAt;
}
