package com.example.demo.repository;

import com.example.demo.entity.PaymentInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// TODO: Annotate this interface to mark it as a Repository component
@Repository
// TODO: Extend the JpaRepository interface to inherit CRUD methods like save()
// Hint: Specify the Entity class and the ID type inside the generics
public interface PaymentRepository extends JpaRepository<PaymentInfo, Long> {

    // Note: No extra methods needed here!
    // We just need the standard methods which comes for free when we extend JpaRepository.
}


