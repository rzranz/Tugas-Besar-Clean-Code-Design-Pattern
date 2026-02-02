package com.trading.command;

public class BuyCommand implements Command {
    private TradeReceiver receiver;
    private String symbol;

    public BuyCommand(TradeReceiver receiver, String symbol) {
        this.receiver = receiver;
        this.symbol = symbol;
    }

    @Override
    public void execute() {
        receiver.buy(symbol);
    }

    @Override
    public void undo() {
        System.out.println("   [UNDO] Reverting BUY command...");
        receiver.sell(symbol); 
    }
}