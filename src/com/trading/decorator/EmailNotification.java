package com.trading.decorator;

import com.trading.order.Order;

public class EmailNotification extends OrderDecorator {

    public EmailNotification(Order decoratedOrder) {
        super(decoratedOrder);
    }

    @Override
    public void execute() {

        super.execute();

        sendEmail();
    }

    private void sendEmail() {
        System.out.println("   [DECORATOR] 📧 Email sent to user: Order " + getOrderId() + " executed.");
    }
}