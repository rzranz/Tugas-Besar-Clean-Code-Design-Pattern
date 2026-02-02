package com.trading.logic;

public class SmartBotContext {
    private TradingAlgorithm algorithm;

    public SmartBotContext(TradingAlgorithm algo) {
        this.algorithm = algo;
    }

    public void setAlgorithm(TradingAlgorithm algo) {
        this.algorithm = algo;
        System.out.println("\n   >> SYSTEM: Switching Trading Logic...");
    }

    public void executeTrade(String symbol, double price) {
        algorithm.analyzeMarket(symbol, price);
    }
}