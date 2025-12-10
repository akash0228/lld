package com.akash.lld.cricinfo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ScoreCard {
    private final List<Innings> innings;
    private final String id;
    private final Match match;
    private final Map<String, Integer> teamScores;

    public ScoreCard(String id, Match match) {
        this.id = id;
        this.match = match;
        this.teamScores = new HashMap<>();
        this.innings = new ArrayList<>();
    }

    public List<Innings> getInnings() {
        return innings;
    }

    public void addInning(Innings inning){
        this.innings.add(inning);
    }

    public void updateScore(String teamId, int score) {
        teamScores.put(teamId, score);
    }

    public String getId() {
        return id;
    }

    public Match getMatch() {
        return match;
    }

    public Map<String, Integer> getTeamScores() {
        return teamScores;
    }
}
