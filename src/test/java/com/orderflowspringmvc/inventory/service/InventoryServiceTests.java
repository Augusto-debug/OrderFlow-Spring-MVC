package com.orderflowspringmvc.inventory.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.orderflowspringmvc.inventory.dto.AddStockRequest;
import com.orderflowspringmvc.inventory.dto.CreateProductRequest;
import com.orderflowspringmvc.inventory.dto.ProductResponse;
import com.orderflowspringmvc.inventory.dto.StockResponse;
import com.orderflowspringmvc.inventory.repository.InMemoryProductRepository;
import com.orderflowspringmvc.inventory.repository.InMemoryStockRepository;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class InventoryServiceTests {

    @Test
    void addStockIncreasesAvailableQuantity() {
        InventoryService service = new InventoryService(new InMemoryProductRepository(), new InMemoryStockRepository());
        ProductResponse product = service.createProduct(new CreateProductRequest("Notebook", "Work laptop", BigDecimal.TEN));

        StockResponse stock = service.addStock(product.id(), new AddStockRequest(5));

        assertThat(stock.availableQuantity()).isEqualTo(5);
        assertThat(stock.reservedQuantity()).isZero();
    }
}
