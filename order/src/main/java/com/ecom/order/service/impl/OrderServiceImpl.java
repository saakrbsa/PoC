package com.ecom.order.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ecom.order.dto.request.OrderRequest;
import com.ecom.order.repo.OrderRepo;
import com.ecom.order.service.OrderService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor 
public class OrderServiceImpl implements OrderService
{
    private final OrderRepo orderRepo;

    @Override
    public String addOrder(OrderRequest orderRequest)
    {
        List<Long> productIds = orderRequest.productIds();

        
        return null;
    }
}
