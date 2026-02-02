package com.trading.logic;

public class SwingAlgo implements TradingAlgorithm {
    @Override
    public void analyzeMarket(String symbol, double currentPrice) {
        System.out.println("   [SWING LOGIC] Analyzing Weekly Trend for " + symbol + "...");
        System.out.println("   [SWING LOGIC] Trend is bullish. Holding position. No action taken.");
    }
}