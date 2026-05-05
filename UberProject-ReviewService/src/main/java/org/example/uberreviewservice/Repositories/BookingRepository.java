package org.example.uberreviewservice.Repositories;


import org.example.uberprojectentityservice.Models.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface BookingRepository extends JpaRepository<Booking, UUID> {

//    @Query("SELECT r from Booking b inner join Review r on b.review=r WHERE b.Id=:bookingId")
//    Review findByBookingId(Long bookingId);
}
