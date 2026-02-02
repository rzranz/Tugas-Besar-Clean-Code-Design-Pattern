package com.trading.observer;

public interface Observer {
    void update(String symbol, double price);
}