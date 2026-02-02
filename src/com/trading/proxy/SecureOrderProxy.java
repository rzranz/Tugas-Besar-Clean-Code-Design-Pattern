package com.trading.proxy;

public class SecureOrderProxy implements OrderService {
    private RealOrderService realService;

    public SecureOrderProxy() {
        this.realService = new RealOrderService();
    }

    @Override
    public void executeEmergencyStop(String user) {
        System.out.println("   [PROXY] Checking authorization for user: " + user);
        
    
        if ("ADMIN".equals(user) || "CEO".equals(user)) {
           
            realService.executeEmergencyStop(user);
        } else {
           
            System.out.println("   [PROXY] ACCESS DENIED! User '" + user + "' is not authorized.");
        }
    }
}