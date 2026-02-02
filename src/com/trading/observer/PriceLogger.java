package com.trading.observer;

public class PriceLogger implements Observer {
    @Override
    public void update(String symbol, double price) {
        System.out.println("   [LOGGER] Data recorded: " + symbol + " @ " + price);
    }
}