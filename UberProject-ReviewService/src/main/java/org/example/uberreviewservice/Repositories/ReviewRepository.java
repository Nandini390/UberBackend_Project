package org.example.uberreviewservice.Repositories;

import org.example.uberprojectentityservice.Models.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ReviewRepository extends JpaRepository<Review, UUID> {
    long countByRatingIsLessThanEqual(Double givenRating);

    List<Review> findAllByRatingIsLessThanEqual(Double givenRating);

    boolean existsByBookingId(UUID bookingId);

    List<Review> findAllByBookingDriverId(UUID driverId);

}
