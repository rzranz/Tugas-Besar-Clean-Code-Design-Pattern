package com.trading.facade;

public class WalletService {
    public boolean checkBalance() {
        System.out.println("   [WALLET] Checking USDT balance...");
        System.out.println("   [WALLET] Balance: $5,000.00 (Sufficient)");
        return true;
    }
}