package com.dp.skyglide.booking.model;

import com.dp.skyglide.flight.model.Flight;
import com.dp.skyglide.user.model.User;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Represents a flight booking made by a passenger.
 */
@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private int numberOfSeats;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status;

    @Column(nullable = false)
    private LocalDateTime bookingTime;

    // ---------------- RELATIONSHIPS ----------------

    /**
     * Passenger who made the booking
     */
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User passenger;

    /**
     * Flight being booked
     */
    @ManyToOne
    @JoinColumn(name = "flight_id", nullable = false)
    private Flight flight;

    // ---------------- Constructors ----------------

    public Booking() {}

    public Booking(int numberOfSeats, BookingStatus status,
                   LocalDateTime bookingTime,
                   User passenger,
                   Flight flight) {
        this.numberOfSeats = numberOfSeats;
        this.status = status;
        this.bookingTime = bookingTime;
        this.passenger = passenger;
        this.flight = flight;
    }

    // ---------------- Getters & Setters ----------------

    public Long getId() {
        return id;
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public LocalDateTime getBookingTime() {
        return bookingTime;
    }

    public void setBookingTime(LocalDateTime bookingTime) {
        this.bookingTime = bookingTime;
    }

    public User getPassenger() {
        return passenger;
    }

    public void setPassenger(User passenger) {
        this.passenger = passenger;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }
}