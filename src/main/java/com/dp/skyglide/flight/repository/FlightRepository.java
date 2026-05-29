package com.dp.skyglide.flight.repository;

import com.dp.skyglide.flight.model.Flight;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface FlightRepository extends JpaRepository<Flight, Long> {
    Page<Flight> findByDepartureCityAndArrivalCity(String departureCity, String arrivalCity, Pageable pageable);

    Page<Flight> findByDepartureCityAndArrivalCityAndDepartureTimeBetween(
            String departureCity, String arrivalCity,
            LocalDateTime start, LocalDateTime end,
            Pageable pageable);
}