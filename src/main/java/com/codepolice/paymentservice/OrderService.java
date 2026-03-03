package com.codepolice.paymentservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
    private final PaymentGateway paymentGateway;

    @Autowired
    public OrderService(@Qualifier("paypalGateway") PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    public void completeOrder(String productName, double amount) {
        System.out.println("Sifariş: " + productName);
        System.out.println("Ödəniş emal edilir...");
        paymentGateway.processPayment(amount);
        System.out.println("Sifariş tamamlandı!\n");
    }
}
