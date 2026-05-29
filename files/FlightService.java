package com.dp.skyglide.flight.service;

import com.dp.skyglide.flight.model.Flight;
import com.dp.skyglide.flight.repository.FlightRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Handles flight business operations.
 */
@Service
public class FlightService {

    private final FlightRepository flightRepository;

    public FlightService(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    /**
     * Create a new flight
     */
    public Flight createFlight(Flight flight) {
        return flightRepository.save(flight);
    }

    /**
     * Search flights by route
     */
    public List<Flight> searchFlights(String from, String to) {
        return flightRepository.findByDepartureCityAndArrivalCity(from, to);
    }

    /**
     * Get all flights
     */
    public List<Flight> getAllFlights() {
        return flightRepository.findAll();
    }
}