package com.akash.lld.cricinfo;

import java.util.ArrayList;
import java.util.List;

public class Over {
    private final int overNumber;
    private List<Ball> balls;

    public Over(int overNumber) {
        this.overNumber = overNumber;
        balls = new ArrayList<>();
    }

    public List<Ball> getBalls() {
        return balls;
    }

    public void addBall(Ball ball) {
        balls.add(ball);
    }

    public int getOverNumber() {
        return overNumber;
    }
}
