package com.flipkart.investing.service;

import com.flipkart.investing.model.Stock;
import com.flipkart.investing.model.User;
import com.flipkart.investing.repository.StockRepository;
import com.flipkart.investing.repository.UserRepository;

import java.util.Map;

public class TradingService {
    private UserRepository userRepository;
    private StockRepository stockRepository;

    public TradingService(UserRepository userRepository, StockRepository stockRepository) {
        this.userRepository = userRepository;
        this.stockRepository = stockRepository;
    }

    public void buyStock(String userId, String symbol, int qty) {
        User user = userRepository.getUser(userId);
        Stock stock = stockRepository.getStock(symbol);

        if(user == null || stock == null) {
            throw new RuntimeException("User or stock not found");
        }

        user.getPortfolio().put(
                symbol, user.getPortfolio().getOrDefault(symbol, 0) + qty
        );
    }

    public void sellStock(String userId, String symbol, int qty) {
        User user = userRepository.getUser(userId);

        int currentQty = user.getPortfolio().getOrDefault(symbol, 0);

        if(currentQty < qty) {
            throw new RuntimeException("Not enough stocks to sell");
        }

        user.getPortfolio().put(symbol, currentQty - qty);
    }

    public void updatePrice(String symbol, double price) {
        Stock stock = stockRepository.getStock(symbol);

        if(stock == null) {
            throw new RuntimeException("No stock found");
        }

        stock.setPrice(price);
    }

    public void viewPortfolio(String userId) {
        User user = userRepository.getUser(userId);

        if(user == null) {
            throw new RuntimeException("No user found");
        }

        Map<String, Integer> portfolio = user.getPortfolio();

        System.out.println("Portfolio for " + userId);

        for(Map.Entry<String, Integer> entry : portfolio.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
