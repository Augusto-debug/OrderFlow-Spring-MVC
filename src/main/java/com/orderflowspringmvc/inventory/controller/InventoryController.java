package com.orderflowspringmvc.inventory.controller;

import com.orderflowspringmvc.inventory.dto.AddStockRequest;
import com.orderflowspringmvc.inventory.dto.StockResponse;
import com.orderflowspringmvc.inventory.service.InventoryService;
import java.util.UUID;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping("/{productId}/add")
    public StockResponse addStock(@PathVariable UUID productId, @RequestBody AddStockRequest request) {
        return inventoryService.addStock(productId, request);
    }

    @GetMapping("/{productId}")
    public StockResponse getStock(@PathVariable UUID productId) {
        return inventoryService.getStock(productId);
    }
}
