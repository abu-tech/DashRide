package com.uber.UberReviewService.services;

import com.uber.UberReviewService.dtos.CreateReviewDto;
import com.uber.UberReviewService.dtos.ReviewDto;
import com.uber.UberReviewService.dtos.UpdateReviewDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ReviewService {

    public ReviewDto createReview(CreateReviewDto review);

    public ReviewDto updateReview(Long id, UpdateReviewDto review);

    public Boolean deleteReview(Long id);

    public ReviewDto findReviewById(Long id);

    public List<ReviewDto> findAllReviews();

    public List<ReviewDto> findAllReviewsLessThanRating(Double rating);

    public ReviewDto findReviewByBookingId(Long bookingId);
}
