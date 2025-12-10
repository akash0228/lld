package com.akash.lld.cricinfo;

import java.util.UUID;

public class Player {
    private final String playerId;
    private final String name;
    private final String role;

    public Player(String name, String role) {
        this.playerId = UUID.randomUUID().toString();
        this.name = name;
        this.role = role;
    }

    public String getPlayerId() {
        return playerId;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }
}
