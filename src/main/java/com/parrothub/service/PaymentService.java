package com.parrothub.service;

import com.parrothub.entity.Payment;
import com.parrothub.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepo;

    public Payment makePayment(Payment payment) {
        return paymentRepo.save(payment);
    }

    public Payment getPaymentByOrder(Long orderId) {
        return paymentRepo.findByOrderId(orderId);
    }

    public void deletePayment(Long id) {
        paymentRepo.deleteById(id);
    }
}
