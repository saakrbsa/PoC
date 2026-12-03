package com.ecom.order.service;

import org.springframework.stereotype.Service;

import com.ecom.order.dto.request.OrderRequest;

@Service
public interface OrderService
{
    public String addOrder(OrderRequest orderRequest);
}
