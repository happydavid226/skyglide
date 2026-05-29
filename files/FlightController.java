package com.dp.skyglide.flight.controller;

import com.dp.skyglide.flight.model.Flight;
import com.dp.skyglide.flight.service.FlightService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Handles flight-related API endpoints.
 */
@RestController
@RequestMapping("/api/flights")
public class FlightController {

    private final FlightService flightService;

    public FlightController(FlightService flightService) {
        this.flightService = flightService;
    }

    /**
     * Create a new flight
     */
    @PostMapping
    public Flight createFlight(@RequestBody Flight flight) {
        return flightService.createFlight(flight);
    }

    /**
     * Search flights by route
     */
    @GetMapping("/search")
    public List<Flight> searchFlights(
            @RequestParam String from,
            @RequestParam String to
    ) {
        return flightService.searchFlights(from, to);
    }

    /**
     * Get all flights
     */
    @GetMapping
    public List<Flight> getAllFlights() {
        return flightService.getAllFlights();
    }
}