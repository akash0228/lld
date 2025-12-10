package com.akash.lld.cricinfo;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class Match {
    private final String matchId;
    private final String matchTitle;
    private final String venue;
    private final LocalDateTime startTime;
    private MatchStatus matchStatus;
    private final List<Team> teams;

    public Match(String matchId, String matchTitle, String venue, LocalDateTime startTime, List<Team> teams) {
        this.matchId = matchId;
        this.matchTitle = matchTitle;
        this.venue = venue;
        this.startTime = startTime;
        this.teams = teams;
        this.matchStatus = MatchStatus.SCHEDULED;
    }

    public String getMatchId() {
        return matchId;
    }

    public MatchStatus getMatchStatus() {
        return matchStatus;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public List<Team> getTeams() {
        return teams;
    }

    public String getMatchTitle() {
        return matchTitle;
    }

    public String getVenue() {
        return venue;
    }

    public void setMatchStatus(MatchStatus matchStatus) {
        this.matchStatus = matchStatus;
    }
}
