package com.trading.order;

import java.util.UUID;

public class MarketOrder implements Order {
    private String assetSymbol;
    private double quantity;
    private String id;

    public MarketOrder(String assetSymbol, double quantity) {
        this.assetSymbol = assetSymbol;
        this.quantity = quantity;
        this.id = UUID.randomUUID().toString();
    }

    @Override
    public void execute() {
        System.out.printf("EXECUTING MARKET ORDER [%s]: Buy %.4f of %s at BEST PRICE%n", 
            id, quantity, assetSymbol);
    }

    @Override
    public String getOrderId() {
        return id;
    }
}