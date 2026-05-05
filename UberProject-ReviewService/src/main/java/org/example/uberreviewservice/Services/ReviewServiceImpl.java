package org.example.uberreviewservice.Services;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.example.uberprojectentityservice.Models.Booking;
import org.example.uberprojectentityservice.Models.BookingStatus;
import org.example.uberprojectentityservice.Models.Driver;
import org.example.uberprojectentityservice.Models.Review;
import org.example.uberreviewservice.Repositories.DriverRepository;
import org.example.uberreviewservice.Repositories.ReviewRepository;
import org.hibernate.FetchNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ReviewServiceImpl implements ReviewService{

    private final ReviewRepository reviewRepository;
    private final DriverRepository driverRepository;

    public ReviewServiceImpl(ReviewRepository reviewRepository, DriverRepository driverRepository){
        this.reviewRepository=reviewRepository;
        this.driverRepository = driverRepository;
    }

    @Override
    public Optional<Review> findReviewById(UUID id) throws EntityNotFoundException{
        Optional<Review> review;
        try {
            review = this.reviewRepository.findById(id);
            if (review.isEmpty()) {
                throw new EntityNotFoundException("Review with id " + id + " not found");
            }
        }catch (Exception e){
            e.printStackTrace();
            if(e.getClass() == EntityNotFoundException.class){
                throw new FetchNotFoundException("Review with id " + id + " not found", id.toString());
            }
            throw new FetchNotFoundException("Unable to fetch, Please try again later!", id.toString());
        }
        return review;
    }

    @Override
    public List<Review> findAllReviews() {
        return reviewRepository.findAll();
    }

    @Override
    public boolean deleteReviewById(UUID id) {
        try {
            Review review = this.reviewRepository.findById(id).orElseThrow(EntityNotFoundException::new);
            this.reviewRepository.delete(review);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    @Transactional
    public Review createReview(Review request) {
        Booking booking = request.getBooking();
        if (booking == null || booking.getId() == null) {
            throw new IllegalArgumentException("Booking is required for a review");
        }
        if (booking.getBookingStatus() != BookingStatus.COMPLETED) {
            throw new IllegalStateException("Review can be created only after booking completion");
        }
        if (reviewRepository.existsByBookingId(booking.getId())) {
            throw new IllegalStateException("Review already exists for this booking");
        }

        Review savedReview = reviewRepository.save(request);
        recalculateDriverRating(booking.getDriver());
        return savedReview;
    }

    @Override
    @Transactional
    public Review updateReview(UUID id, Review newReviewData) {
        Review review = reviewRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        if(newReviewData.getRating() != null){
            review.setRating(newReviewData.getRating());
        }
        if(newReviewData.getContent() != null){
            review.setContent(newReviewData.getContent());
        }
        Review savedReview = reviewRepository.save(review);
        recalculateDriverRating(savedReview.getBooking().getDriver());
        return savedReview;
    }

    private void recalculateDriverRating(Driver driver) {
        if (driver == null || driver.getId() == null) {
            return;
        }
        List<Review> reviews = reviewRepository.findAllByBookingDriverId(driver.getId());
        if (reviews.isEmpty()) {
            return;
        }
        double average = reviews.stream()
                .map(Review::getRating)
                .filter(rating -> rating != null)
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(driver.getRating() == null ? 0.0 : driver.getRating());
        driver.setRating(average);
        driverRepository.save(driver);
    }
}
