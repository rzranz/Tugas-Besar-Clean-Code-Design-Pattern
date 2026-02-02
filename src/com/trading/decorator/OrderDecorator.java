package com.trading.decorator;

import com.trading.order.Order;

public abstract class OrderDecorator implements Order {
    protected Order decoratedOrder;

    public OrderDecorator(Order decoratedOrder) {
        this.decoratedOrder = decoratedOrder;
    }

    @Override
    public void execute() {
        decoratedOrder.execute();
    }

    @Override
    public String getOrderId() {
        return decoratedOrder.getOrderId();
    }
}