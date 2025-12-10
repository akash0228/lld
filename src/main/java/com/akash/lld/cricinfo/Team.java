package com.akash.lld.cricinfo;

import java.util.List;
import java.util.UUID;

public class Team {
    private final List<Player> players;
    private final String teamName;
    private final String teamId;

    public Team(List<Player> players, String teamName, String id) {
        this.players = players;
        this.teamName = teamName;
        this.teamId = id;
    }
}
