package com.example.Payment.Gateway.Integration.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/webhook")
public class WebhookController {


        @PostMapping
        public String handleWebhook(@RequestBody String payload) {

            System.out.println(payload);

            return "Webhook Received";
        }

}
