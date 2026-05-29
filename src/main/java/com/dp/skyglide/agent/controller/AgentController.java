package com.dp.skyglide.agent.controller;

import com.dp.skyglide.airline.model.Airline;
import com.dp.skyglide.airline.repository.AirlineRepository;
import com.dp.skyglide.user.model.Role;
import com.dp.skyglide.user.model.User;
import com.dp.skyglide.user.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/agents")
public class AgentController {

    private final UserRepository userRepository;
    private final AirlineRepository airlineRepository;
    private final PasswordEncoder passwordEncoder;

    public AgentController(UserRepository userRepository,
                           AirlineRepository airlineRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.airlineRepository = airlineRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AIRLINE_ADMIN')")
    public ResponseEntity<User> createAgent(@RequestBody User user, @RequestParam Long airlineId) {
        Airline airline = airlineRepository.findById(airlineId)
                .orElseThrow(() -> new RuntimeException("Airline not found"));

        user.setRole(Role.AGENT);
        user.setAirline(airline);
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return ResponseEntity.ok(userRepository.save(user));
    }

    @GetMapping("/airline/{airlineId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AIRLINE_ADMIN')")
    public ResponseEntity<List<User>> getAgentsByAirline(@PathVariable Long airlineId) {
        List<User> agents = userRepository.findByAirlineIdAndRole(airlineId, Role.AGENT);
        return ResponseEntity.ok(agents);
    }
}