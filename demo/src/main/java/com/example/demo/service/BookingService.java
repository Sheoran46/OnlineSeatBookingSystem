package com.example.demo.service;

import com.example.demo.entity.Flight;
import com.example.demo.entity.PaymentInfo;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.repository.FlightRepository;
import com.example.demo.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

// TODO: Annotate this class to mark it as a Service component in Spring
@Service
public class BookingService {

    // TODO: Define private final fields for FlightRepository and PaymentRepository
    private final FlightRepository flightRepository;
    private final PaymentRepository paymentRepository;

    // TODO: Inject the repositories via the constructor (Constructor Injection)
    public BookingService(FlightRepository flightRepository, PaymentRepository paymentRepository) {
        this.flightRepository = flightRepository;
        this.paymentRepository = paymentRepository;
    }

    // TODO: Add the Critical Annotation!
    // We need to ensure that the Seat Update and Payment Save happen together.
    // If an error occurs, everything should be rolled back.
    @Transactional
    public String bookFlight(PaymentInfo paymentInfo) {

        // 1: Fetch Flight info
        // TODO: Use the flightRepository to find the flight by its ID.
        // Hint: This returns an Optional<Flight>
        Optional<Flight> flightOptional = flightRepository.findById(paymentInfo.getId());
        Flight flight;

        // 2: Handle the Optional (Safe Check)
        // TODO: Check if the Optional contains a value (is it present?)
        if (flightOptional.isPresent()) {
            // TODO: If yes, extract the Flight object from the Optional box
            flight = flightOptional.get();
        } else {
            // If no, throw a RuntimeException saying "Flight not found!"
            throw new RuntimeException("Flight not found!");
        }

        // 3: Validate Seats
        // TODO: Check if the flight's available seats are 0 or less.
        // If true, throw a RuntimeException saying "Flight is fully booked!"
        if (flight.getAvailableSeats()==0) {
            throw new RuntimeException("Flight is fully booked!");
        }

        // 4: Deduct Seat (Database Update #1)
        // TODO: Decrease the flight's available seats by 1
        flight.setAvailableSeats(flight.getAvailableSeats()-1);

        // TODO: Save the updated flight object back to the repository
        flightRepository.save(flight);

        // 5: Validate Payment (The Rollback Trigger)
        // TODO: Check if the payment amount is greater than 500.
        // If it is, throw a RuntimeException.
        // THIS EXCEPTION IS WHAT TRIGGERS THE ROLLBACK!
        if (paymentInfo.getAmount()>500.00) {
            throw new RuntimeException("Payment Failed: Limit Exceeded. Transaction Rolled Back.");
        }

        // STEP 6: Save Payment (Database Update #2)
        // TODO: Save the paymentInfo object to the paymentRepository
        paymentRepository.save(paymentInfo);

        return "Booking Confirmed for " + paymentInfo.getPassengerName();
    }
}


