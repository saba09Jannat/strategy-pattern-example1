package com.example.Strategy.Pattern.example;


import org.springframework.stereotype.Component;

@Component("creditCard")
public class CreditCardPayment implements PaymentStrategy {

    public void pay(int amount){

        System.out.println("Paid " + amount + " using Credit Card");
    }

}
