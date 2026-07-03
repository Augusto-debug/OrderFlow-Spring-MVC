package com.orderflowspringmvc.inventory.repository;

import com.orderflowspringmvc.inventory.model.Stock;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryStockRepository {

    private final Map<UUID, Stock> stocks = new ConcurrentHashMap<>();

    public Stock save(Stock stock) {
        stocks.put(stock.getProductId(), stock);
        return stock;
    }

    public Optional<Stock> findByProductId(UUID productId) {
        return Optional.ofNullable(stocks.get(productId));
    }
}
