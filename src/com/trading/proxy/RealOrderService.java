package com.trading.proxy;

public class RealOrderService implements OrderService {
    @Override
    public void executeEmergencyStop(String user) {
    
        System.out.println("   [DANGER] PANIC BUTTON PRESSED BY " + user);
        System.out.println("   [DANGER] SELLING ALL ASSETS IMMEDIATELY...");
        System.out.println("   [SUCCESS] Portfolio is now 100% USDT.");
    }
}