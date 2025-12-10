package com.akash.lld.cricinfo;

import com.akash.lldpractise.tictactoe.Player;

public class Ball {
    private final int ballNumber;
    private final Player bowler;
    private final Player batsman;
    private final String result;

    public Ball(int ballNumber, Player bowler, Player batsman, String result) {
        this.ballNumber = ballNumber;
        this.bowler = bowler;
        this.batsman = batsman;
        this.result = result;
    }

    public int getBallNumber() {
        return ballNumber;
    }

    public String getResult() {
        return result;
    }

    public Player getBatsman() {
        return batsman;
    }

    public Player getBowler() {
        return bowler;
    }
}
