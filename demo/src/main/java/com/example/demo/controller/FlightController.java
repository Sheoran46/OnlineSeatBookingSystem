package com.example.demo.controller;

import com.example.demo.entity.Flight;
import com.example.demo.entity.PaymentInfo;
import com.example.demo.repository.FlightRepository;
import com.example.demo.service.BookingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

// TODO: Annotate this class as a REST Controller
@RestController
// TODO: Set the base URL path for all endpoints to "/api"
@RequestMapping("/api")
public class FlightController {

    // TODO: Define private final fields for BookingService and FlightRepository
    private final FlightRepository flightRepository;
    private final BookingService bookingService;

    // TODO: Implement Constructor Injection to initialize the Service and Repository
    public FlightController(FlightRepository flightRepository, BookingService bookingService) {
        this.flightRepository = flightRepository;
        this.bookingService = bookingService;
    }

    // save or add a new flight
    @PostMapping("/flight")
    public ResponseEntity<Flight> addFlight(@RequestBody Flight flight) {
        return new ResponseEntity<>(flightRepository.save(flight), HttpStatus.CREATED);
    }

    // Endpoint 1: Get Seat Count (GET /api/{id})
    // TODO: Map this method to a GET request with a dynamic ID in the URL (e.g., /1)
    @GetMapping("/{id}")
    public Flight getFlight(@PathVariable Long id) {

        // TODO: Ask the flightRepository to find the flight by the given ID
        // Remember: It returns an Optional<Flight>
        Optional<Flight> flightOptional = flightRepository.findById(id);

        // TODO: Check if the flight exists (is present?)
        if (flightOptional.isPresent()) {
            // TODO: If yes, return the Flight object from inside the Optional
            return flightOptional.get();
        } else {
            // TODO: If no, throw a RuntimeException with message "Flight not found"
            throw new RuntimeException("Flight not found!");
        }
    }

    // Endpoint 2: Book a Flight (POST /api/book)
    // TODO: Map this method to a POST request at "/book"
    @PostMapping("/book")
    // TODO: Use @RequestBody to map the incoming JSON to the PaymentInfo object
    public ResponseEntity<String> bookFlight(@RequestBody PaymentInfo paymentInfo) {
        try {
            // TODO: Call the bookingService to book the flight and store the result string
            String result =  bookingService.bookFlight(paymentInfo);

            // TODO: Return a 200 OK response containing the result string
            return ResponseEntity.ok(result);

        } catch (RuntimeException e) {
            // THE CATCH BLOCK (Handling the Rollback Response)
            // If the Service throws an exception (because of payment failure),
            // we catch it here and send a 500 Error to the frontend.

            // TODO: Return a status of 500 (Internal Server Error) with the exception message (e.getMessage())
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
}


