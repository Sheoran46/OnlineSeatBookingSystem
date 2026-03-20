package com.example.demo.repository;

import com.example.demo.entity.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// TODO: Annotate this interface to mark it as a Repository component
@Repository
// TODO: Extend the JpaRepository interface, specifying the entity type and the ID type
//
public interface FlightRepository extends JpaRepository<Flight, Long> {

    // Note: We don't need to write any methods here!
    // Spring Data JPA automatically provides methods like save(), findById(), and findAll()
    // just by extending the JpaRepository interface.
}


