package com.dp.skyglide.flight.service;

import com.dp.skyglide.flight.model.Flight;
import com.dp.skyglide.flight.repository.FlightRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class FlightService {

    private final FlightRepository flightRepository;

    public FlightService(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    public Flight createFlight(Flight flight) {
        flight.setAvailableSeats(flight.getTotalSeats());
        return flightRepository.save(flight);
    }

    public Page<Flight> searchFlights(String from, String to, LocalDate date, String airline, Pageable pageable) {
        if (from != null && to != null && date != null) {
            LocalDateTime startOfDay = date.atStartOfDay();
            LocalDateTime endOfDay = date.plusDays(1).atStartOfDay();
            return flightRepository.findByDepartureCityAndArrivalCityAndDepartureTimeBetween(
                    from, to, startOfDay, endOfDay, pageable);
        } else if (from != null && to != null) {
            return flightRepository.findByDepartureCityAndArrivalCity(from, to, pageable);
        }
        return flightRepository.findAll(pageable);
    }

    public Page<Flight> getAllFlights(Pageable pageable) {
        return flightRepository.findAll(pageable);
    }

    public Flight updateFlight(Long flightId, Flight updatedFlight) {
        Flight existing = flightRepository.findById(flightId)
                .orElseThrow(() -> new RuntimeException("Flight not found"));

        existing.setDepartureTime(updatedFlight.getDepartureTime());
        existing.setArrivalTime(updatedFlight.getArrivalTime());
        existing.setAvailableSeats(updatedFlight.getAvailableSeats());

        return flightRepository.save(existing);
    }
}