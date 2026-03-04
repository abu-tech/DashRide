package com.uber.UberReviewService.mappers.impl;

import com.uber.UberReviewService.dtos.CreateReviewDto;
import com.uber.UberReviewService.dtos.ReviewDto;
import com.uber.UberReviewService.entities.Booking;
import com.uber.UberReviewService.entities.Review;
import com.uber.UberReviewService.mappers.BookingMapper;
import com.uber.UberReviewService.mappers.ReviewMapper;
import org.springframework.stereotype.Component;

@Component
public class ReviewMapperImpl implements ReviewMapper {

    private final BookingMapper bookingMapper;

    ReviewMapperImpl(BookingMapper bookingMapper) {
        this.bookingMapper = bookingMapper;
    }

    @Override
    public Review createReviewDtoToReview(CreateReviewDto createReviewDto, Booking booking) {
        return Review
                .builder()
                .content(createReviewDto.getContent())
                .rating(createReviewDto.getRating())
                .booking(booking)
                .build();
    }

    @Override
    public ReviewDto reviewToReviewDto(Review review) {
        return ReviewDto
                .builder()
                .id(review.getId())
                .content(review.getContent())
                .rating(review.getRating())
                .booking(bookingMapper.toBookingDto(review.getBooking()))
                .createdAt(review.getCreatedAt())
                .updatedAt(review.getUpdatedAt())
                .build();
    }
}
