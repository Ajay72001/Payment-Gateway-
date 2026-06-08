package com.example.Payment.Gateway.Integration.service;

import com.example.Payment.Gateway.Integration.entity.Payment;
import com.example.Payment.Gateway.Integration.repository.PaymentRepository;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    public JSONObject createOrder(Double amount) {

        JSONObject response = new JSONObject();

        String orderId = "order_demo_" + System.currentTimeMillis();

        Payment payment = new Payment();
        payment.setOrderId(orderId);
        payment.setAmount(amount);

        paymentRepository.save(payment);

        response.put("id", orderId);
        response.put("amount", amount * 100);
        response.put("currency", "INR");
        response.put("status", "created");

        return response;
    }
}