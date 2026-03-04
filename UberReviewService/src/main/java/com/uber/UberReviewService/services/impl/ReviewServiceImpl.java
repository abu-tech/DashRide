package com.uber.UberReviewService.services.impl;

import com.uber.UberReviewService.dtos.CreateReviewDto;
import com.uber.UberReviewService.dtos.ReviewDto;
import com.uber.UberReviewService.dtos.UpdateReviewDto;
import com.uber.UberReviewService.entities.Booking;
import com.uber.UberReviewService.entities.Review;
import com.uber.UberReviewService.mappers.ReviewMapper;
import com.uber.UberReviewService.repositories.BookingRepository;
import com.uber.UberReviewService.repositories.ReviewRepository;
import com.uber.UberReviewService.services.ReviewService;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {

    private static final Logger logger = LoggerFactory.getLogger(ReviewServiceImpl.class);
    private final ReviewRepository reviewRepository;
    private final BookingRepository bookingRepository;
    private final ReviewMapper reviewMapper;

    public ReviewServiceImpl(ReviewRepository reviewRepository, BookingRepository bookingRepository , ReviewMapper reviewMapper) {
        this.reviewRepository = reviewRepository;
        this.reviewMapper = reviewMapper;
        this.bookingRepository = bookingRepository;
    }

    @Override
    @Transactional
    public ReviewDto createReview(CreateReviewDto createReviewDto) {
        try {
            Booking booking = bookingRepository.findById(createReviewDto.getBookingId())
                    .orElseThrow(() -> new EntityNotFoundException("Booking with id " + createReviewDto.getBookingId() + " does not exist"));

            Review review = reviewMapper.createReviewDtoToReview(createReviewDto, booking);
            System.out.println("Mapped Review: " + review);
            Review savedReview = reviewRepository.save(review);
            logger.info("Review created successfully with ID: {}", savedReview.getId());
            return reviewMapper.reviewToReviewDto(savedReview);
        } catch (Exception e) {
            logger.error("Unexpected error while creating review: {}", e.getMessage());
            throw new RuntimeException("Failed to create review", e);
        }
    }

    @Override
    @Transactional
    public ReviewDto updateReview(Long id, UpdateReviewDto updateReviewDto) {
        try {
            Review existingReview = reviewRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Review not found with ID: " + id));

            // Update the fields of the existing review
            if (updateReviewDto.getContent() != null) {
                existingReview.setContent(updateReviewDto.getContent());
            }
            if (updateReviewDto.getRating() != null) {
                existingReview.setRating(updateReviewDto.getRating());
            }

            // Save the updated review
            Review updatedReview = reviewRepository.save(existingReview);
            logger.info("Review updated successfully with ID: {}", updatedReview.getId());
            return reviewMapper.reviewToReviewDto(updatedReview);
        } catch (Exception e) {
            logger.error("Unexpected error while updating review: {}", e.getMessage());
            throw new RuntimeException("Failed to update review", e);
        }
    }

    @Override
    @Transactional
    public Boolean deleteReview(Long id) {
        try {
            if (!reviewRepository.existsById(id)) {
                throw new EntityNotFoundException("Review not found with ID: " + id);
            }
            reviewRepository.deleteById(id);
            logger.info("Review deleted successfully with ID: {}", id);
            return true;
        } catch (Exception e) {
            logger.error("Unexpected error while deleting review: {}", e.getMessage());
            throw new RuntimeException("Failed to delete review", e);
        }
    }

    @Override
    public ReviewDto findReviewById(Long id) {
        try {
            Review response = reviewRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Review not found with ID: " + id));

            return reviewMapper.reviewToReviewDto(response);
        } catch (Exception e) {
            logger.error("Unexpected error while finding review by ID: {}", e.getMessage());
            throw new RuntimeException("Failed to fetch review", e);
        }
    }

    @Override
    public List<ReviewDto> findAllReviews() {
        try {
            // Fetch all reviews and map to DTOs
            List<Review> reviews = reviewRepository.findAll();
            return reviews.stream()
                    .map(reviewMapper::reviewToReviewDto)
                    .toList();
        } catch (Exception e) {
            logger.error("Unexpected error while fetching all reviews: {}", e.getMessage());
            throw new RuntimeException("Failed to fetch reviews", e);
        }
    }

    @Override
    public List<ReviewDto> findAllReviewsLessThanRating(Double rating) {
        try {
            List<Review> reviews = reviewRepository.findAllByRatingLessThan(rating);
            logger.info("Retrieved {} reviews with rating less than given rating", reviews.size());
            return reviews.stream()
                    .map(reviewMapper::reviewToReviewDto)
                    .toList();
        } catch (Exception e) {
            logger.error("Unexpected error while fetching reviews with low rating: {}", e.getMessage());
            throw new RuntimeException("Failed to fetch low-rated reviews", e);
        }
    }

    @Override
    public ReviewDto findReviewByBookingId(Long bookingId) {
        try {
            Review review = reviewRepository.findReviewByBooking_Id(bookingId);
            if (review == null) {
                throw new EntityNotFoundException("Review not found for booking ID: " + bookingId);
            }
            return reviewMapper.reviewToReviewDto(review);
        } catch (Exception e) {
            logger.error("Unexpected error while finding review by booking ID: {}", e.getMessage());
            throw new RuntimeException("Failed to fetch review by booking ID", e);
        }
    }
}