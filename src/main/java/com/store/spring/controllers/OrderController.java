package com.store.spring.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.store.spring.dto.OrderRequest;
import com.store.spring.entities.Order;
import com.store.spring.services.OrderService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor

public class OrderController {

        private final OrderService orderService;

        @PostMapping
        public Order createOrder(@Valid  @RequestBody OrderRequest orderRequest){
            return orderService.createOrder(orderRequest);
        }
}
