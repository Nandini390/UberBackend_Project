package org.example.uberreviewservice.Adapters;

import lombok.RequiredArgsConstructor;
import org.example.uberprojectentityservice.Models.Booking;
import org.example.uberprojectentityservice.Models.Review;
import org.example.uberreviewservice.Dtos.CreateReviewDto;
import org.example.uberreviewservice.Repositories.BookingRepository;
import org.example.uberreviewservice.Repositories.ReviewRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CreaterReviewDtoToReviewAdapterImpl implements CreateReviewDtoToReviewAdapter{

    private final BookingRepository bookingRepository;

    @Override
    public Review convertDto(CreateReviewDto createReviewDto) {
        Optional<Booking> booking= bookingRepository.findById(createReviewDto.getBookingId());
        return booking.map(value-> Review.builder()
                           .rating(createReviewDto.getRating())
                           .booking(booking.get())
                           .content(createReviewDto.getContent())
                           .build()).orElse(null);
    }
}