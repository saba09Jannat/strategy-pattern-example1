package com.example.Strategy.Pattern.example;


import org.springframework.stereotype.Component;

@Component("payPalPayment")
public class PayPalPayment implements PaymentStrategy{

    public void pay(int amount){

        System.out.println("Paid " + amount + " using PayPal");
    }
}
