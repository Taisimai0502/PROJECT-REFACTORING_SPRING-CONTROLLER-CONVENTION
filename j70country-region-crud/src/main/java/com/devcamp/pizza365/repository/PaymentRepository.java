package com.devcamp.pizza365.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.devcamp.pizza365.model.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
