package com.dp.skyglide.booking.repository;

import com.dp.skyglide.booking.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
/**
 * Repository for Booking entity.
 */
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByPassengerId(Long passengerId);
}
