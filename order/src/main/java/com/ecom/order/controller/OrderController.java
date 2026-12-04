package com.ecom.order.controller;

import org.springframework.web.bind.annotation.*;

import com.ecom.order.dto.request.OrderRequest;
import com.ecom.order.dto.response.MessageResponse;
import com.ecom.order.service.OrderService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/v1/order")
@RequiredArgsConstructor
public class OrderController
{
    private final OrderService orderService;

    @PostMapping
    public MessageResponse createOrders(@RequestBody OrderRequest orderRequest)
    {
        return orderService.createOrders(orderRequest);
    }
}
