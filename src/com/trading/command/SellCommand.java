package com.trading.command;

public class SellCommand implements Command {
    private TradeReceiver receiver;
    private String symbol;

    public SellCommand(TradeReceiver receiver, String symbol) {
        this.receiver = receiver;
        this.symbol = symbol;
    }

    @Override
    public void execute() {
        receiver.sell(symbol);
    }

    @Override
    public void undo() {
        System.out.println("   [UNDO] Reverting SELL command...");
        receiver.buy(symbol); 
    }
}