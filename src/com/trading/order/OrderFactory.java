package com.trading.order;

public class OrderFactory {
    
    public enum OrderType {
        MARKET, LIMIT
    }

    public static Order createOrder(OrderType type, String symbol, double quantity, double price) {
        switch (type) {
            case MARKET:
                return new MarketOrder(symbol, quantity);
            case LIMIT:
                if (price <= 0) {
                    throw new IllegalArgumentException("Limit price must be positive");
                }
                return new LimitOrder(symbol, quantity, price);
            default:
                throw new IllegalArgumentException("Unknown order type");
        }
    }
}