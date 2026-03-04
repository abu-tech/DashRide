package com.uber.UberReviewService.mappers;

import com.uber.UberReviewService.dtos.CreateReviewDto;
import com.uber.UberReviewService.dtos.ReviewDto;
import com.uber.UberReviewService.entities.Booking;
import com.uber.UberReviewService.entities.Review;

public interface ReviewMapper {
    public Review createReviewDtoToReview(CreateReviewDto createReviewDto, Booking booking);

    public ReviewDto reviewToReviewDto(Review review);
}
