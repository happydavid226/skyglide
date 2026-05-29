package com.dp.skyglide.admin.controller;

import com.dp.skyglide.airline.model.Airline;
import com.dp.skyglide.airline.repository.AirlineRepository;
import com.dp.skyglide.booking.repository.BookingRepository;
import com.dp.skyglide.flight.repository.FlightRepository;
import com.dp.skyglide.user.model.User;
import com.dp.skyglide.user.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final AirlineRepository airlineRepository;
    private final UserRepository userRepository;
    private final FlightRepository flightRepository;
    private final BookingRepository bookingRepository;

    public AdminController(AirlineRepository airlineRepository,
                           UserRepository userRepository,
                           FlightRepository flightRepository,
                           BookingRepository bookingRepository) {
        this.airlineRepository = airlineRepository;
        this.userRepository = userRepository;
        this.flightRepository = flightRepository;
        this.bookingRepository = bookingRepository;
    }

    @GetMapping("/statistics")
    public ResponseEntity<Map<String, Long>> getStatistics() {
        Map<String, Long> stats = new HashMap<>();
        stats.put("totalAirlines", airlineRepository.count());
        stats.put("totalUsers", userRepository.count());
        stats.put("totalFlights", flightRepository.count());
        stats.put("totalBookings", bookingRepository.count());
        return ResponseEntity.ok(stats);
    }

    @PutMapping("/users/{userId}/disable")
    public ResponseEntity<String> disableUser(@PathVariable Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setDisabled(true);
        userRepository.save(user);
        return ResponseEntity.ok("User disabled successfully");
    }

    @PutMapping("/airlines/{airlineId}/disable")
    public ResponseEntity<String> disableAirline(@PathVariable Long airlineId) {
        Airline airline = airlineRepository.findById(airlineId)
                .orElseThrow(() -> new RuntimeException("Airline not found"));
        airline.setActive(false);
        airlineRepository.save(airline);
        return ResponseEntity.ok("Airline disabled successfully");
    }
}