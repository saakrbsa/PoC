package com.ecom.inventory.dto.response;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor 
public class InventoryResponse
{
    private Long id;

    private String productName;

    private String productDescription;

    private String productSku;

    private int stockRemaining;
}
