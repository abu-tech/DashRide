package com.uber.UberReviewService.dtos;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateReviewDto {
    private String content;
    private Double rating;
}
