package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

// TODO: Mark this class as a JPA Entity so it maps to a database table
@Entity
@Getter
@Setter
public class PaymentInfo {

    // TODO: Mark this field as the Primary Key
    @Id
    // TODO: Configure the ID to Auto-Increment (GenerationType.IDENTITY)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String passengerName;
    private double amount;

    // Links payment to flight
    private Long flightId;

    // No-Argument Constructor (Required by JPA)
    public PaymentInfo() {

    }

    // TODO: Create an All-Arguments Constructor to initialize all fields
    // (id, passengerName, amount, flightId)
    public PaymentInfo(String passengerName, double amount, Long flightId) {
        this.passengerName = passengerName;
        this.amount = amount;
        this.flightId = flightId;
    }


            // TODO: Write Getters and Setters for all 4 fields:
            // You have 2 options:
            // 1. Manually write them
            // 2. Use Lombok annotations to generate them automatically using @Getter and @Setter

}


