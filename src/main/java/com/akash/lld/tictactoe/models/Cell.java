package com.akash.lld.tictactoe.models;

public class Cell {
    private Symbol symbol;

    public Cell(){
        symbol = Symbol.EMPTY;
    }

    public void setSymbol(Symbol symbol) {
        this.symbol = symbol;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public boolean isEmpty(){
        return symbol == Symbol.EMPTY;
    }
}
