package com.uber.UberReviewService.repositories;

import com.uber.UberReviewService.entities.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findAllByRatingLessThan(Double rating);

    Review findReviewByBooking_Id(Long bookingId);
}
