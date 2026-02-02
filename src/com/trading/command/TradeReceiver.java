package com.trading.command;

public class TradeReceiver {
    public void buy(String symbol) {
        System.out.println("   [RECEIVER] BUYING " + symbol + " (Position Opened)");
    }

    public void sell(String symbol) {
        System.out.println("   [RECEIVER] SELLING " + symbol + " (Position Closed)");
    }
}