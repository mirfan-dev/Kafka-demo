package com.substring.foodie.order.controller;

import com.substring.foodie.order.dto.OrderCreateRequestDto;
import com.substring.foodie.order.entity.Order;
import com.substring.foodie.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;


    @PostMapping
    public ResponseEntity<Order> orderCreated(@RequestBody OrderCreateRequestDto createRequestDto){

        Order order=orderService.createOrder(createRequestDto);
        return new ResponseEntity<>(order, HttpStatus.CREATED);
    }


}
