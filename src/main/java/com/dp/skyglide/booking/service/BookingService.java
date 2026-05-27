package com.dp.skyglide.booking.service;

import com.dp.skyglide.booking.model.Booking;
import com.dp.skyglide.booking.model.BookingStatus;
import com.dp.skyglide.booking.repository.BookingRepository;
import com.dp.skyglide.flight.model.Flight;
import com.dp.skyglide.flight.repository.FlightRepository;
import com.dp.skyglide.user.model.User;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Handles booking logic:
 * - seat validation
 * - booking creation
 * - seat updates
 */
@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final FlightRepository flightRepository;

    public BookingService(BookingRepository bookingRepository,
                          FlightRepository flightRepository) {
        this.bookingRepository = bookingRepository;
        this.flightRepository = flightRepository;
    }

    /**
     * Book a flight for a user
     */
    public Booking bookFlight(User passenger, Flight flight, int seats) {

        // 1. check availability
        if (flight.getAvailableSeats() < seats) {
            throw new RuntimeException("Not enough seats available");
        }

        // 2. reduce seats
        flight.setAvailableSeats(flight.getAvailableSeats() - seats);
        flightRepository.save(flight);

        // 3. create booking
        Booking booking = new Booking();
        booking.setPassenger(passenger);
        booking.setFlight(flight);
        booking.setNumberOfSeats(seats);
        booking.setStatus(BookingStatus.CONFIRMED);
        booking.setBookingTime(LocalDateTime.now());

        return bookingRepository.save(booking);
    }

    /**
     * Get bookings of a user
     */
    public List<Booking> getUserBookings(Long userId) {
        return bookingRepository.findByPassengerId(userId);
    }
}