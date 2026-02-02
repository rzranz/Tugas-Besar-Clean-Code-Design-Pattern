package com.trading.observer;

public class AutoTrader implements Observer {
    private String botName;

    public AutoTrader(String name) {
        this.botName = name;
    }

    @Override
    public void update(String symbol, double price) {
        if (price < 40000) {
            System.out.println("   [AutoTrader - " + botName + "] BUY SIGNAL! " + symbol + " is cheap ($" + price + ")");
        } else {
            System.out.println("   [AutoTrader - " + botName + "] Monitoring " + symbol + "... (Current: $" + price + ")");
        }
    }
}