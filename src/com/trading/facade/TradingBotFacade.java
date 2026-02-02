package com.trading.facade;

public class TradingBotFacade {
    private DatabaseService db;
    private WalletService wallet;
    private RiskCheck risk;

    public TradingBotFacade() {
        this.db = new DatabaseService();
        this.wallet = new WalletService();
        this.risk = new RiskCheck();
    }

    public void startBot() {
        System.out.println("\n--- INITIALIZING TRADING BOT ---");
        db.connect();
        risk.validate();
        if (wallet.checkBalance()) {
            System.out.println("--- BOT STARTED SUCCESSFULLY (READY TO TRADE) ---");
        }
    }

    public void stopBot() {
        System.out.println("\n--- STOPPING TRADING BOT ---");
        db.disconnect();
        System.out.println("--- BOT STOPPED ---");
    }
}