package com.dp.skyglide.flight.repository;

import com.dp.skyglide.flight.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FlightRepository extends JpaRepository<Flight, Long> {
    List<Flight> findByDepartureCityAndArrivalCity(String departureCity, String arrivalCity);
}
