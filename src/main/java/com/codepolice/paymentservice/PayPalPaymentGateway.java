package com.codepolice.paymentservice;

import org.springframework.stereotype.Component;
@Component("paypalGateway")
public class PayPalPaymentGateway implements PaymentGateway {
    @Override
    public void processPayment(double amount){
        System.out.println(amount + " mebleg PayPal vasitesi ile odenildi");
    }
}
