package com.trading.adapter;

public interface PriceSource {
    double getPrice(String symbol);
}