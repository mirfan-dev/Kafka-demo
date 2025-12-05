package com.substring.foodie.order.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderDto{

    private String orderId;
    private Integer amount;
    private String status;
}
