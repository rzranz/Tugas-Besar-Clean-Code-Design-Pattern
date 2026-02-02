package com.trading.observer;

import java.util.ArrayList;
import java.util.List;

public class CryptoPriceTicker implements Subject {
    private List<Observer> observers;
    private String symbol;
    private double price;

    public CryptoPriceTicker(String symbol) {
        this.symbol = symbol;
        this.observers = new ArrayList<>();
    }

    public void setPrice(double newPrice) {
        this.price = newPrice;
        System.out.println("\n[TICKER] Harga " + symbol + " berubah ke $" + price);
        notifyObservers();
    }

    @Override
    public void registerObserver(Observer o) {
        observers.add(o);
    }

    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(symbol, price);
        }
    }
}