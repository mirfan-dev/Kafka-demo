package com.substring.foodie.payment.functions;

public record OrderDto(
        String orderId,
        Integer amount,
        String status
) { }
