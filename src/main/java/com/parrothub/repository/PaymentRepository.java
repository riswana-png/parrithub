package com.parrothub.repository;

import com.parrothub.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    // Optional: find payment by order
    Payment findByOrderId(Long orderId);
}
