package com.ecom.order.dto.request;

import java.util.List;

import jakarta.validation.constraints.NotNull;

public record OrderRequest(@NotNull List<Long> productIds)
{
}
