package com.flipkart.investing.repository;

import com.flipkart.investing.model.Stock;

import java.util.HashMap;
import java.util.Map;

public class StockRepository {
    Map<String, Stock> stocks = new HashMap<>();

    public void addStock(Stock stock) {
        stocks.put(stock.getSymbol(), stock);
    }

    public Stock getStock(String symbol) {
        return stocks.get(symbol);
    }
}
