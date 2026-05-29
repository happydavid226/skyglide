package com.dp.skyglide.airline.repository;

import com.dp.skyglide.airline.model.Airline;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository for Airline entity.
 */
public interface AirlineRepository extends JpaRepository<Airline, Long> {
}