package com.codepolice.paymentservice;

public interface PaymentGateway {
    void processPayment(double amount);
}
