package com.ecom.inventory.dto.request;

public record InventoryRequest (String productName, String productDescription, String productSku, int stockToBeAdded)
{
    
}
    