package com.dp.skyglide.booking.service;

import com.dp.skyglide.booking.model.Booking;
import com.dp.skyglide.booking.model.BookingStatus;
import com.dp.skyglide.booking.repository.BookingRepository;
import com.dp.skyglide.email.service.EmailService;
import com.dp.skyglide.flight.model.Flight;
import com.dp.skyglide.flight.repository.FlightRepository;
import com.dp.skyglide.user.model.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final FlightRepository flightRepository;
    private final EmailService emailService;

    public BookingService(BookingRepository bookingRepository,
                          FlightRepository flightRepository,
                          EmailService emailService) {
        this.bookingRepository = bookingRepository;
        this.flightRepository = flightRepository;
        this.emailService = emailService;
    }

    @Transactional
    public Booking bookFlight(User passenger, Long flightId, int seats) {
        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() -> new RuntimeException("Flight not found"));

        if (flight.getAvailableSeats() < seats) {
            throw new RuntimeException("Not enough seats available");
        }

        flight.setAvailableSeats(flight.getAvailableSeats() - seats);
        flightRepository.save(flight);

        Booking booking = new Booking();
        booking.setPassenger(passenger);
        booking.setFlight(flight);
        booking.setNumberOfSeats(seats);
        booking.setStatus(BookingStatus.CONFIRMED);
        booking.setBookingTime(LocalDateTime.now());

        Booking savedBooking = bookingRepository.save(booking);

        // Send confirmation email (non-blocking, failure doesn't rollback transaction)
        try {
            emailService.sendBookingConfirmation(savedBooking, passenger);
        } catch (Exception e) {
            // Log but don't rollback - email failure shouldn't cancel booking
            System.err.println("Email failed: " + e.getMessage());
        }

        return savedBooking;
    }

    @Transactional
    public Booking cancelBooking(Long bookingId, User passenger) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (!booking.getPassenger().getId().equals(passenger.getId())) {
            throw new RuntimeException("You can only cancel your own bookings");
        }

        if (booking.getFlight().getDepartureTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Cannot cancel flight that has already departed");
        }

        booking.setStatus(BookingStatus.CANCELLED);

        Flight flight = booking.getFlight();
        flight.setAvailableSeats(flight.getAvailableSeats() + booking.getNumberOfSeats());
        flightRepository.save(flight);

        return bookingRepository.save(booking);
    }

    public List<Booking> getUserBookings(Long userId) {
        return bookingRepository.findByPassengerId(userId);
    }
}