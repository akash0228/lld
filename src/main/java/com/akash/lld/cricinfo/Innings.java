package com.akash.lld.cricinfo;

import java.util.ArrayList;
import java.util.List;

public class Innings {
    private final String battingTeamId;
    private final String bowlingTeamId;
    private final List<Over> overs;


    public Innings(String battingTeamId, String bowlingTeamId) {
        this.battingTeamId = battingTeamId;
        this.bowlingTeamId = bowlingTeamId;
        this.overs = new ArrayList<>();
    }

    public String getBattingTeamId() {
        return battingTeamId;
    }

    public String getBowlingTeamId() {
        return bowlingTeamId;
    }

    public List<Over> getOvers() {
        return overs;
    }

    public void addOver(Over over) {
        this.overs.add(over);
    }
}
