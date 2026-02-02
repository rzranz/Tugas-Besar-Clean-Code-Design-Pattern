package com.trading.template;

public class CryptoBot extends TradingProcedure {
    @Override
    protected void connectToMarket() {
        System.out.println("   [CRYPTO] Connecting to Binance WebSocket API...");
    }

    @Override
    protected void downloadMarketData() {
        System.out.println("   [CRYPTO] Downloading BTC/USDT Ticks...");
    }

    @Override
    protected void executeTrade() {
        System.out.println("   [CRYPTO] Buying 0.05 BTC via API Key.");
    }
}