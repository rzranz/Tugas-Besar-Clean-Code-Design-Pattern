package com.trading.logic;

public interface TradingAlgorithm {
    void analyzeMarket(String symbol, double currentPrice);
}