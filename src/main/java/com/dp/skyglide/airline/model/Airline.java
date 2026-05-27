package com.dp.skyglide.airline.model;


import jakarta.persistence.*;

/**
 * Represents an airline company in the system.
 * Airlines own flights and have internal staff (admins, agents).
 */
@Entity
@Table(name = "airlines")
public class Airline {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false , unique = true)
    private String name;

    @Column(nullable = false)
    private String country;

    public Airline(String name, String country) {
        this.name = name;
        this.country = country;
    }
    public Airline() {}

    public Airline(Long id, String name, String country) {
        this.id = id;
        this.name = name;
        this.country = country;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
}
