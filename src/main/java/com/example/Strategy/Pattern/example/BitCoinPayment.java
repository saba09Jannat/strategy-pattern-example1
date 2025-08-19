package com.example.Strategy.Pattern.example;


import org.springframework.stereotype.Component;

@Component("bitcoin")
public class BitCoinPayment implements PaymentStrategy{

    public void pay(int amount){

        System.out.println("Paid " + amount + " using Bitcoin");
    }
}
