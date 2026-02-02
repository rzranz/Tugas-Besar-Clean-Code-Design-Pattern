package com.trading.decorator;

import com.trading.order.Order;

public class TelegramNotification extends OrderDecorator {

    public TelegramNotification(Order decoratedOrder) {
        super(decoratedOrder);
    }

    @Override
    public void execute() {
        super.execute();
        sendTelegramAlert();
    }

    private void sendTelegramAlert() {
        System.out.println("   [DECORATOR] 📱 Telegram Alert sent to Group VIP.");
    }
}