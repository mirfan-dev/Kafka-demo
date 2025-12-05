package com.substring.foodie.payment.functions;


import org.springframework.messaging.Message;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
public class OrderFunctions {

    @Bean
    public Consumer<Message<OrderDto>> orderEvents() {
        return message -> {
            OrderDto orderDto=message.getPayload();
            System.out.println("Order Event received");
            System.out.println("Delivery process started");
            System.out.println("Order ID: " + orderDto.orderId());
            System.out.println("Amount: " + orderDto.amount());
            System.out.println("Status: " + orderDto.status());
        };
    }
}

