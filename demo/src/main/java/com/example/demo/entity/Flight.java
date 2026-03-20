package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

// TODO: Mark this class as a JPA Entity so it maps to a database table named 'Flight'
@Entity
@Getter
@Setter
public class Flight {

    // TODO: Mark this field as the Primary Key
    @Id
    // TODO: Configure the ID to Auto-Increment
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String flightNumber;
    private String destination;
    private int availableSeats;

    // Create a No-Argument Constructor (Required by JPA)
    public Flight() {

    }

    // TODO: Create an All-Arguments Constructor to initialize all fields
    public Flight(String flightNumber, String destination, int availableSeats) {
        this.flightNumber = flightNumber;
        this.destination = destination;
        this.availableSeats = availableSeats;
    }

    // TODO:  Write the Getters and Setters for all 4 fields
    // You have 2 options:
    // 1. Manually write them
    // 2. Use Lombok annotations to generate them automatically using @Getter and @Setter


}