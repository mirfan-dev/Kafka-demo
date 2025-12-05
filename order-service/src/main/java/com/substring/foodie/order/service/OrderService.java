package com.substring.foodie.order.service;

import com.substring.foodie.order.dto.OrderCreateRequestDto;
import com.substring.foodie.order.entity.Order;


public interface OrderService {

    public Order createOrder(OrderCreateRequestDto orderCreateRequestDto);
}
