package com.trading.market;

import java.util.Random;

public class MarketDataStream {

    private static MarketDataStream instance;
    private Random random;

    private MarketDataStream() {
        System.out.println("[MarketDataStream] Connecting to Exchange Server...");
        try {
            
            Thread.sleep(1000); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("[MarketDataStream] CONNECTION ESTABLISHED (WebSocket Open)");
        this.random = new Random();
    }

    public static synchronized MarketDataStream getInstance() {
        if (instance == null) {
            instance = new MarketDataStream();
        }
        return instance;
    }

    public double getPrice(String symbol) {
       
        double basePrice = 40000.00;
        return basePrice + (random.nextDouble() * 1000);
    }
}