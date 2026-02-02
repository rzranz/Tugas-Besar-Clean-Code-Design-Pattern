package com.trading.command;

public interface Command {
    void execute(); 
    void undo();    
}