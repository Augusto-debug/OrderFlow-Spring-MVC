package com.orderflowspringmvc.inventory.service;

import com.orderflowspringmvc.common.exception.BusinessException;
import com.orderflowspringmvc.inventory.dto.AddStockRequest;
import com.orderflowspringmvc.inventory.dto.CreateProductRequest;
import com.orderflowspringmvc.inventory.dto.ProductResponse;
import com.orderflowspringmvc.inventory.dto.StockResponse;
import com.orderflowspringmvc.inventory.model.Product;
import com.orderflowspringmvc.inventory.model.Stock;
import com.orderflowspringmvc.inventory.repository.InMemoryProductRepository;
import com.orderflowspringmvc.inventory.repository.InMemoryStockRepository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    private final InMemoryProductRepository productRepository;
    private final InMemoryStockRepository stockRepository;

    public InventoryService(InMemoryProductRepository productRepository, InMemoryStockRepository stockRepository) {
        this.productRepository = productRepository;
        this.stockRepository = stockRepository;
    }

    public ProductResponse createProduct(CreateProductRequest request) {
        validateCreateProductRequest(request);
        Product product = new Product(
                UUID.randomUUID(),
                request.name().trim(),
                request.description(),
                request.price(),
                true,
                LocalDateTime.now()
        );

        productRepository.save(product);
        stockRepository.save(new Stock(product.getId()));
        return ProductResponse.from(product);
    }

    public List<ProductResponse> listProducts() {
        return productRepository.findAll().stream()
                .sorted(Comparator.comparing(Product::getCreatedAt))
                .map(ProductResponse::from)
                .toList();
    }

    public ProductResponse getProduct(UUID id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Product not found"));
        return ProductResponse.from(product);
    }

    public StockResponse addStock(UUID productId, AddStockRequest request) {
        if (request == null || request.quantity() == null || request.quantity() <= 0) {
            throw new BusinessException("Quantity must be greater than zero");
        }

        productRepository.findById(productId)
                .orElseThrow(() -> new BusinessException("Product not found"));

        Stock stock = stockRepository.findByProductId(productId)
                .orElseGet(() -> stockRepository.save(new Stock(productId)));
        stock.add(request.quantity());
        return StockResponse.from(stock);
    }

    public StockResponse getStock(UUID productId) {
        productRepository.findById(productId)
                .orElseThrow(() -> new BusinessException("Product not found"));
        Stock stock = stockRepository.findByProductId(productId)
                .orElseThrow(() -> new BusinessException("Stock not found"));
        return StockResponse.from(stock);
    }

    private void validateCreateProductRequest(CreateProductRequest request) {
        if (request == null) {
            throw new BusinessException("Request body is required");
        }
        if (request.name() == null || request.name().isBlank()) {
            throw new BusinessException("Product name is required");
        }
        if (request.price() == null || request.price().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("Product price must be greater than zero");
        }
    }
}
