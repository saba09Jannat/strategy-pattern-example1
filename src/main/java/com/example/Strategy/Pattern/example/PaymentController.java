package com.example.Strategy.Pattern.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    private PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping("/{paymentType}/{amount}")
    public String payment(@PathVariable String paymentType,@PathVariable int amount) {
        try {
            paymentService.pay(paymentType, amount);
            return "Payment done using " + paymentType;
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        }

    }
}
