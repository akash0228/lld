package com.akash.lld.tictactoe;

import com.akash.lld.tictactoe.models.Cell;
import com.akash.lld.tictactoe.models.Symbol;

public class Board {
    public Cell grid[][];
    private int movesCount;
    private final int size;

    public Board(int size) {
        this.size = size;
        grid = new Cell[size][size];
        movesCount = 0;
        initialiseBoard();
    }

    private void initialiseBoard() {
        for(int i = 0; i < size; i++){
            for(int j =0; j< size; j++){
                grid[i][j] = new Cell();
            }
        }
    }

    public boolean isValidMove(int row, int col){
        return row>=0 && row<size && col>=0 && col<size && grid[row][col].isEmpty();
    }

    public void placeMove(int row, int col, Symbol symbol){
        grid[row][col].setSymbol(symbol);
    }

    public boolean checkWin(Symbol symbol){
        //check rows
        for(int i = 0; i< size; i++){
            boolean rowWin = true;
            for(int j = 0; j<size; j++){
                if(grid[i][j].getSymbol() != symbol)
                    rowWin = false;
            }
            if(rowWin) return true;
        }

        //check cols
        for(int i = 0; i< size; i++){
            boolean colWin = true;
            for(int j = 0; j<size; j++){
                if(grid[j][i].getSymbol() != symbol)
                    colWin = false;
            }
            if(colWin) return true;
        }

        //check diagonal
        boolean diag1 = true, diag2 = true;
        for(int i=0; i<size; i++){
            if(grid[i][i].getSymbol()!=symbol) diag1=false;
            if(grid[i][size-i-1].getSymbol()!=symbol) diag2=false;
        }

        return diag1 || diag2;
    }

    public boolean isFull() {
        return movesCount == size * size;
    }

    public  void reset(){
        for(int i = 0; i < size; i++){
            for(int j =0; j< size; j++){
                grid[i][j].setSymbol(Symbol.EMPTY);
            }
        }
    }

    public void print(){
        for(int i = 0; i < size; i++){
            for(int j =0; j< size; j++){
                System.out.println(grid[i][j].getSymbol()+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
}
