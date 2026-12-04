package com.ecom.order.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ecom.order.config.FeignClientConfig;
import com.ecom.order.dto.request.OrderRequest;
import com.ecom.order.dto.response.ApiDefaultResponse;
import com.ecom.order.dto.response.InventoryResponse;
import com.ecom.order.dto.response.MessageResponse;
import com.ecom.order.exception.OrderException;
import com.ecom.order.repo.OrderRepo;
import com.ecom.order.service.OrderService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor 
public class OrderServiceImpl implements OrderService
{
    private final OrderRepo orderRepo;

    private final FeignClientConfig feignClientConfig;

    @Override
    @Transactional
    public MessageResponse createOrders(OrderRequest orderRequest)
    {
        List<Long> productIds = orderRequest.productIds();

        for(Long productId : productIds)
        {
            ApiDefaultResponse<InventoryResponse> data = feignClientConfig.listInventoryById(productId);

            InventoryResponse response = data.data();

            String productName = response.productName();
            int stocksRemaining = response.stockRemaining();

            if(stocksRemaining <= 0)
                throw new OrderException("Stock not found for " + productName);
        }

        return null;
    }
}
