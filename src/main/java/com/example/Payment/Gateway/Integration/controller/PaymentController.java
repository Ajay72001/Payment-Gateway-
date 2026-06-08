package com.example.Payment.Gateway.Integration.controller;

import com.example.Payment.Gateway.Integration.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/create-order")
    public String createOrder(@RequestParam Double amount) throws Exception {
        return paymentService.createOrder(amount).toString();
    }
}