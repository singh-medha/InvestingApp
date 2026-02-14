package com.flipkart.investing.model;

import java.util.HashMap;
import java.util.Map;

public class User {
    private String id;
    private String name;

    private Map<String, Integer> portfolio;

    public User(String id, String name) {
        this.id = id;
        this.name = name;
        this.portfolio = new HashMap<>();
    }

    public String getId() {
        return id;
    }

    public Map<String, Integer> getPortfolio() {
        return portfolio;
    }
}
