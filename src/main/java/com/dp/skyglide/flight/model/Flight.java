package com.dp.skyglide.flight.model;

import com.dp.skyglide.airline.model.Airline;
import com.dp.skyglide.user.model.User;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Represents a flight operated by an airline.
 * Flights are created by agents and belong to an airline.
 */
@Entity
@Table(name = "flights")
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String flightNumber;

    @Column(nullable = false)
    private String departureCity;

    @Column(nullable = false)
    private String arrivalCity;

    @Column(nullable = false)
    private LocalDateTime departureTime;

    @Column(nullable = false)
    private LocalDateTime arrivalTime;

    @Column(nullable = false)
    private int totalSeats;

    @Column(nullable = false)
    private int availableSeats;

    // ---------------- RELATIONSHIPS ----------------

    /**
     * Many flights belong to one airline
     */
    @ManyToOne
    @JoinColumn(name = "airline_id", nullable = false)
    private Airline airline;

    /**
     * Flight created by an agent (User with role AGENT)
     */
    @ManyToOne
    @JoinColumn(name = "created_by_agent_id", nullable = false)
    private User createdByAgent;


    public Flight() {}

    public Flight(String flightNumber,
                  String departureCity,
                  String arrivalCity,
                  LocalDateTime departureTime,
                  LocalDateTime arrivalTime,
                  int totalSeats,
                  int availableSeats,
                  Airline airline,
                  User createdByAgent) {

        this.flightNumber = flightNumber;
        this.departureCity = departureCity;
        this.arrivalCity = arrivalCity;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.totalSeats = totalSeats;
        this.availableSeats = availableSeats;
        this.airline = airline;
        this.createdByAgent = createdByAgent;
    }

    // ---------------- Getters & Setters ----------------

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getDepartureCity() {
        return departureCity;
    }

    public void setDepartureCity(String departureCity) {
        this.departureCity = departureCity;
    }

    public String getArrivalCity() {
        return arrivalCity;
    }

    public void setArrivalCity(String arrivalCity) {
        this.arrivalCity = arrivalCity;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
        this.departureTime = departureTime;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(LocalDateTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public Airline getAirline() {
        return airline;
    }

    public void setAirline(Airline airline) {
        this.airline = airline;
    }

    public User getCreatedByAgent() {
        return createdByAgent;
    }

    public void setCreatedByAgent(User createdByAgent) {
        this.createdByAgent = createdByAgent;
    }
}