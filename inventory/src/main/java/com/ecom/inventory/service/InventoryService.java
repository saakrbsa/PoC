package com.ecom.inventory.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ecom.inventory.dto.request.InventoryRequest;
import com.ecom.inventory.dto.response.ApiDefaultResponse;
import com.ecom.inventory.dto.response.MessageResponse;

@Service 
public interface InventoryService
{
    public MessageResponse addInventories(InventoryRequest inventoryRequest);
    public ApiDefaultResponse listInventories(List<Long> ids);
    public ApiDefaultResponse listInventoryById(Long id);
    public MessageResponse updateInventory(Long id, InventoryRequest updateInventoryRequest);
}
