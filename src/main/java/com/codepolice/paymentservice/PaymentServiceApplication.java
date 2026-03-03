package com.codepolice.paymentservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class PaymentServiceApplication {

    public static void main(String[] args) {


        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);


        OrderService orderService = context.getBean(OrderService.class);


        orderService.completeOrder("iPhone 15 Pro", 2499.99);
        orderService.completeOrder("MacBook Air",   3199.00);
    }

}
