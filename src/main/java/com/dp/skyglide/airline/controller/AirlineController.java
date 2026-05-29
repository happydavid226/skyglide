package com.dp.skyglide.airline.controller;

import com.dp.skyglide.airline.dto.AirlineDTO;
import com.dp.skyglide.airline.model.Airline;
import com.dp.skyglide.airline.repository.AirlineRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/airlines")
public class AirlineController {

    private final AirlineRepository airlineRepository;

    public AirlineController(AirlineRepository airlineRepository) {
        this.airlineRepository = airlineRepository;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Airline> createAirline(@Valid @RequestBody AirlineDTO airlineDTO) {
        Airline airline = new Airline(
                airlineDTO.getName(),
                airlineDTO.getCode(),
                airlineDTO.getCountry(),
                airlineDTO.getEmail(),
                airlineDTO.getPhone()
        );
        airline.setActive(true);
        return ResponseEntity.ok(airlineRepository.save(airline));
    }

    @GetMapping
    public ResponseEntity<List<Airline>> getAllAirlines() {
        return ResponseEntity.ok(airlineRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Airline> getAirlineById(@PathVariable Long id) {
        return airlineRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Airline> updateAirline(@PathVariable Long id, @Valid @RequestBody AirlineDTO airlineDTO) {
        Airline airline = airlineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Airline not found"));

        airline.setName(airlineDTO.getName());
        airline.setCode(airlineDTO.getCode());
        airline.setCountry(airlineDTO.getCountry());
        airline.setEmail(airlineDTO.getEmail());
        airline.setPhone(airlineDTO.getPhone());

        return ResponseEntity.ok(airlineRepository.save(airline));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteAirline(@PathVariable Long id) {
        airlineRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}