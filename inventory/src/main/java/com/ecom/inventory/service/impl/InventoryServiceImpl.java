package com.ecom.inventory.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import com.ecom.inventory.dto.request.InventoryRequest;
import com.ecom.inventory.dto.response.ApiDefaultResponse;
import com.ecom.inventory.dto.response.InventoryResponse;
import com.ecom.inventory.dto.response.MessageResponse;
import com.ecom.inventory.entity.Inventory;
import com.ecom.inventory.exception.InventoryException;
import com.ecom.inventory.repo.InventoryRepo;
import com.ecom.inventory.service.InventoryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor 
public class InventoryServiceImpl implements InventoryService
{
    private final InventoryRepo inventoryRepo;

    @Override
    @Transactional
    public MessageResponse addInventories(InventoryRequest inventoryRequest)
    {
        String productSku = inventoryRequest.productSku();

        existsByProductSku(productSku);

        Inventory inventory = Inventory
                                    .builder()
                                        .productName(inventoryRequest.productName())
                                        .productDescription(inventoryRequest.productDescription())
                                        .productSku(productSku)
                                        .stockRemaining(inventoryRequest.stockToBeAdded())
                                    .build();

        inventoryRepo.save(inventory);

        return new MessageResponse("Inventory Details Added");
    }

    @Override
    public ApiDefaultResponse listInventories(List<Long> ids)
    {
        List<InventoryResponse> responseDataList = new ArrayList<>();

        List<Inventory> inventoryList;

        if(!CollectionUtils.isEmpty(ids))
            inventoryList = inventoryRepo.findAllById(ids);

        else
            inventoryList = inventoryRepo.findAll();

        if(!CollectionUtils.isEmpty(inventoryList))
            inventoryList.forEach(i ->  {
                                            InventoryResponse ir = new InventoryResponse();
                                            BeanUtils.copyProperties(i, ir);
                                            responseDataList.add(ir);
                                        });

        return new ApiDefaultResponse(responseDataList);
    }

    @Override
    public ApiDefaultResponse listInventoryById(Long id)
    {
        InventoryResponse responseData = new InventoryResponse();

        Inventory inventory = getInventoryById(id);

        BeanUtils.copyProperties(inventory, responseData);

        System.out.println("inventory: " + inventory);
        System.out.println("responseData: " + responseData);

        return new ApiDefaultResponse(responseData);
    }

    @Override
    @Transactional
    public MessageResponse updateInventory(Long id, InventoryRequest updateInventoryRequest)
    {
        Inventory existingInventory = getInventoryById(id);

        String productName = updateInventoryRequest.productName();
        String productDescription = updateInventoryRequest.productDescription();
        Integer stockToBeAdded = updateInventoryRequest.stockToBeAdded();

        if(StringUtils.hasText(productName))
            existingInventory.setProductName(productName);

        if(StringUtils.hasText(productDescription))
            existingInventory.setProductDescription(productDescription);

        String productSku = updateInventoryRequest.productSku();

        if(StringUtils.hasText(productSku))
        {
            existsByProductSku(productSku);
            existingInventory.setProductSku(productSku);
        }

        if(stockToBeAdded != null && stockToBeAdded > 0)
        {
            int stockRemaining = existingInventory.getStockRemaining();

            existingInventory.setStockRemaining(stockRemaining + stockToBeAdded);
        }

        inventoryRepo.save(existingInventory);

        return new MessageResponse("Inventory Updated");
    }

    private void existsByProductSku(String productSku)
    {
        boolean productExists = inventoryRepo.existsByProductSku(productSku);

        if(productExists)
            throw new InventoryException("Inventory already has this Product. Please Update the stock");
    }

    private Inventory getInventoryById(Long id)
    {
        return  inventoryRepo.findById(id)
                            .orElseThrow(() -> new InventoryException("Inventory not found"));
    }
}
