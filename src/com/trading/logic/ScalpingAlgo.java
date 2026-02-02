package com.trading.logic;

public class ScalpingAlgo implements TradingAlgorithm {
    @Override
    public void analyzeMarket(String symbol, double currentPrice) {
        System.out.println("   [SCALPING LOGIC] Checking 1-minute chart for " + symbol + "...");
        System.out.println("   [SCALPING LOGIC] Price fluctuation is high. Placing Quick BUY Order at " + currentPrice);
    }
}