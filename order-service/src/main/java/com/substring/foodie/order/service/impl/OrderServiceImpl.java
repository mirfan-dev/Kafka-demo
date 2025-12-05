package com.substring.foodie.order.service.impl;

import com.substring.foodie.order.dto.OrderCreateRequestDto;
import com.substring.foodie.order.dto.OrderDto;
import com.substring.foodie.order.entity.Order;
import com.substring.foodie.order.repository.OrderRepository;
import com.substring.foodie.order.service.OrderService;
import lombok.RequiredArgsConstructor;

import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.integration.support.MessageBuilder;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final StreamBridge streamBridge;


    @Override
    public Order createOrder(OrderCreateRequestDto orderCreateRequestDto) {
        Order order = new Order();
        order.setUserId(orderCreateRequestDto.getUserId());
        order.setProductId(orderCreateRequestDto.getProductId());
        order.setAmount(orderCreateRequestDto.getAmount());
        order.setStatus(orderCreateRequestDto.getStatus());


        order.setOrderId(UUID.randomUUID().toString());
        order.setOrderDate(LocalDate.now());



        // Save entity
        Order savedOrder = orderRepository.save(order);

        OrderDto orderDto = new OrderDto(
                savedOrder.getOrderId(),
                savedOrder.getAmount(),
                savedOrder.getStatus()
        );

        Message<OrderDto> message= MessageBuilder.withPayload(orderDto).build();
        streamBridge.send("orderCreated-out-0",message);


        // Map back to DTO and return
        return savedOrder;
    }
}
