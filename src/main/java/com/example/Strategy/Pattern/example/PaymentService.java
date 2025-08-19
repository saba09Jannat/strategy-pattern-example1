package com.example.Strategy.Pattern.example;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PaymentService {

    private final Map<String,PaymentStrategy> strategyMap;

    public PaymentService(List<PaymentStrategy> strategies){
         strategyMap=new HashMap<>();

         for (PaymentStrategy paymentStrategy:strategies){

             String beanName= paymentStrategy.getClass().getAnnotation(Component.class).value();
             strategyMap.put(beanName,paymentStrategy);
         }

    }

    public void pay(String paymentMethod, int amount){
        PaymentStrategy strategy=strategyMap.get(paymentMethod);
        if(strategy==null)
            throw new IllegalArgumentException("payment type not found");
        strategy.pay(amount);
    }
}
