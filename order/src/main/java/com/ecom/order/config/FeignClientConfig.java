package com.ecom.order.config;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.ecom.order.dto.response.ApiDefaultResponse;
import com.ecom.order.dto.response.InventoryResponse;

@FeignClient(name = "inventory", path = "/api/v1/inventory")
public interface FeignClientConfig
{
    @GetMapping("/{id}")
    ApiDefaultResponse<InventoryResponse> listInventoryById(@PathVariable Long id);
}
