package com.ecom.order.service;

import org.springframework.stereotype.Service;

import com.ecom.order.dto.request.OrderRequest;
import com.ecom.order.dto.response.MessageResponse;

@Service
public interface OrderService
{
    public MessageResponse createOrders(OrderRequest orderRequest);
}
