package com.akash.lldpractise.stackoverflow;

public class User {
    private final String name;
    private final String id;
    private int score;

    public User(String name, String id) {
        this.name = name;
        this.id = id;
        this.score = 0;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public int getScore() {
        return score;
    }

    public void addScore(int newPoint) {
        score+=newPoint;
    }
}
