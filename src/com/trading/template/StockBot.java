package com.trading.template;

public class StockBot extends TradingProcedure {
    @Override
    protected void connectToMarket() {
        System.out.println("   [STOCK] Login to Mandiri Sekuritas...");
    }

    @Override
    protected void downloadMarketData() {
        System.out.println("   [STOCK] Fetching IHSG Daily Chart...");
    }

    @Override
    protected void executeTrade() {
        System.out.println("   [STOCK] Purchasing 100 Lots of BBCA.");
    }

    @Override
    protected boolean customerWantsAnalysis() {
        return false;
    }
}