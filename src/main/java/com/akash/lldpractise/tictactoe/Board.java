package com.akash.lldpractise.tictactoe;

public class Board {
    private Cell[][] cells;
    private int moves;
    private GameStatus gameStatus;

    public Board(){
        this.cells = new Cell[3][3];
        this.moves = 0;
        gameStatus = GameStatus.IN_PROGRESS;
        initialise();
    }

    private void initialise() {
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                cells[i][j] = new Cell();
            }
        }
    }

    public void reset() {
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                cells[i][j] = new Cell();
            }
        }
        gameStatus = GameStatus.IN_PROGRESS;
    }

    public boolean canMove(int row, int col, Player player) {
        return row<3 && row>=0 && col<3 && col>=0 && cells[row][col].isEmpty();
    }

    public boolean checkWin(Player player){
        //row
        for(int i=0; i<3; i++){
            boolean rowWin = true;
            for(int j=0; j<3; j++){
                if(cells[i][j].getSymbol() != player.getSymbol()) rowWin = false;
            }
            if(rowWin) return true;
        }

        //col
        for(int i=0; i<3; i++){
            boolean colWin = true;
            for(int j=0; j<3; j++){
                if(cells[j][i].getSymbol() != player.getSymbol()) colWin = false;
            }
            if(colWin) return true;
        }

        //diagonal
        boolean diag1=true, diag2=true;
        for(int i=0; i<3; i++){
            if(cells[i][i].getSymbol() != player.getSymbol()) diag1 = false;
            if(cells[3-i-1][3-i-1].getSymbol() != player.getSymbol()) diag2 = false;
        }


        return diag1 || diag2;
    }

    public void move(int row, int col, Player player) {
        cells[row][col].setSymbol(player.getSymbol());
        moves++;
    }

    public void print(){
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                System.out.println(cells[i][j].getSymbol()+" ");
            }
            System.out.println();
        }
    }

    public boolean isFull(){
        return moves==9;
    }
}
