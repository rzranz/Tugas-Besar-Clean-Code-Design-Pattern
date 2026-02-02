package com.trading.order;

import java.util.UUID;

public class LimitOrder implements Order {
    private String assetSymbol;
    private double quantity;
    private double limitPrice;
    private String id;

    public LimitOrder(String assetSymbol, double quantity, double limitPrice) {
        this.assetSymbol = assetSymbol;
        this.quantity = quantity;
        this.limitPrice = limitPrice;
        this.id = UUID.randomUUID().toString();
    }

    @Override
    public void execute() {
        System.out.printf("PLACING LIMIT ORDER [%s]: Buy %.4f of %s at $%.2f%n", 
            id, quantity, assetSymbol, limitPrice);
    }

    @Override
    public String getOrderId() {
        return id;
    }
}