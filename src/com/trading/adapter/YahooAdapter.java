package com.trading.adapter;

public class YahooAdapter implements PriceSource {
    private YahooFinanceAPI yahooAPI;

    public YahooAdapter(YahooFinanceAPI yahooAPI) {
        this.yahooAPI = yahooAPI;
    }

    @Override
    public double getPrice(String symbol) {

        System.out.println("[Adapter] Converting request for " + symbol);
        return yahooAPI.getMarketTicker(symbol);
    }
}