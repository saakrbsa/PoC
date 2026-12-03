package com.ecom.inventory.controller;

import com.ecom.inventory.dto.request.InventoryRequest;
import com.ecom.inventory.dto.response.ApiDefaultResponse;
import com.ecom.inventory.dto.response.MessageResponse;
import com.ecom.inventory.service.InventoryService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/inventories")
@RequiredArgsConstructor
@Validated                                          //  Required for @Size and @Positive on @RequestParam / @PathVariable
public class InventoryController
{
    private final InventoryService inventoryService;

    @PostMapping
    public ResponseEntity<MessageResponse> addInventories(@Valid @RequestBody InventoryRequest inventoryRequest)
    {
        return ResponseEntity.status(201).body(inventoryService.addInventories(inventoryRequest));
    }

    @GetMapping()
    public ResponseEntity<ApiDefaultResponse> listInventories(@RequestParam(required = false) 
                                                              @Size(max = 100, message = "Cannot fetch more than 100 IDs at once") 
                                                              List<@Positive Long> ids)
    {
        return ResponseEntity.status(200).body(inventoryService.listInventories(ids));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiDefaultResponse> listInventoryById(@PathVariable Long id)
    {
        return ResponseEntity.status(200).body(inventoryService.listInventoryById(id));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<MessageResponse> updateInventory(@PathVariable Long id, @RequestBody InventoryRequest updateInventoryRequest)
    {
        return ResponseEntity.status(200).body(inventoryService.updateInventory(id, updateInventoryRequest));
    }
}
