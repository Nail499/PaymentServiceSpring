package com.codepolice.paymentservice;

import org.springframework.stereotype.Component;
@Component("stripeGateway")
public class StripePaymentGateway implements PaymentGateway {
    @Override
    public void processPayment(double amount) {
        System.out.println(amount + "mebleg Stripe vasitesi ile odenildi");
    }

}
