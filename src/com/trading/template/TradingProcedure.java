package com.trading.template;

public abstract class TradingProcedure {

    public final void runSession() {
        connectToMarket();
        downloadMarketData();

        if (customerWantsAnalysis()) {
            analyzeData();
        }

        executeTrade();
        closeSession();
    }

    protected abstract void connectToMarket();

    protected abstract void downloadMarketData();

    protected abstract void executeTrade();

    protected void closeSession() {
        System.out.println("   [TEMPLATE] Closing connection cleanly.");
    }

    protected void analyzeData() {
        System.out.println("   [TEMPLATE] Default Analysis: Running Moving Average...");
    }

    protected boolean customerWantsAnalysis() {
        return true;
    }
}