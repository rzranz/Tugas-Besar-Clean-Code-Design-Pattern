package com.trading.command;

import java.util.Stack;

public class TradingInvoker {

    private Stack<Command> history = new Stack<>();

    public void executeCommand(Command cmd) {
        cmd.execute();
        history.push(cmd); 
    }

    public void undoLastCommand() {
        if (history.isEmpty()) {
            System.out.println("   [INFO] Nothing to undo.");
            return;
        }
        Command lastCmd = history.pop(); 
        lastCmd.undo(); 
    }
}