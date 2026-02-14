package com.flipkart.investing.app;

import com.flipkart.investing.model.Stock;
import com.flipkart.investing.model.User;
import com.flipkart.investing.repository.StockRepository;
import com.flipkart.investing.repository.UserRepository;
import com.flipkart.investing.service.TradingService;

public class Main {
    public static void main(String[] args) {
        UserRepository userRepository = new UserRepository();
        StockRepository stockRepository = new StockRepository();

        TradingService tradingService = new TradingService(userRepository, stockRepository);

        userRepository.addUser(new User("U1", "Medha"));

        stockRepository.addStock(new Stock("AAPL", 150));
        stockRepository.addStock(new Stock("GOOG", 2000));

        //buy stock

        tradingService.buyStock("U1", "AAPL", 5);

        //view portfolio

        tradingService.viewPortfolio("U1");
    }
}
