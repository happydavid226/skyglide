package com.dp.skyglide.booking.controller;

import com.dp.skyglide.booking.model.Booking;
import com.dp.skyglide.booking.service.BookingService;
import com.dp.skyglide.flight.model.Flight;
import com.dp.skyglide.user.model.User;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Handles booking operations.
 */
@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    /**
     * Book a flight
     */
    @PostMapping
    public Booking bookFlight(
            @RequestParam Long userId,
            @RequestParam Long flightId,
            @RequestParam int seats
    ) {

        // TEMP approach (later JWT will replace this)
        User user = new User();
        user.setId(userId);

        Flight flight = new Flight();
        flight.setId(flightId);

        return bookingService.bookFlight(user, flight, seats);
    }

    /**
     * Get bookings of user
     */
    @GetMapping("/user/{userId}")
    public List<Booking> getUserBookings(@PathVariable Long userId) {
        return bookingService.getUserBookings(userId);
    }
}