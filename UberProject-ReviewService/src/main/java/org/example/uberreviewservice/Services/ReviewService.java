package org.example.uberreviewservice.Services;


import org.example.uberprojectentityservice.Models.Review;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public interface ReviewService {

    public Optional<Review> findReviewById(UUID reviewId);

    public List<Review> findAllReviews();

    public boolean deleteReviewById(UUID id);

    public Review createReview(Review request);

    public Review updateReview(UUID id, Review request);
}
