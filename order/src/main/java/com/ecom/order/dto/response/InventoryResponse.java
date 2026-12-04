package com.ecom.order.dto.response;

public record InventoryResponse(Long id, String productName, String productDescription, String productSku, int stockRemaining)
{
}
