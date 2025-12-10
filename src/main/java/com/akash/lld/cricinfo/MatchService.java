package com.akash.lld.cricinfo;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MatchService {
    private static MatchService instance;
    private final Map<String, Match> matches;

    private MatchService() {
        this.matches = new ConcurrentHashMap<>();
    }

    public static synchronized MatchService getInstance() {
        if (instance == null) {
            instance = new MatchService();
        }
        return instance;
    }

    public void addMatch(Match match) {
        matches.put(match.getMatchId(), match);
    }

    public Match getMatch(String matchid) {
        return matches.get(matchid);
    }

    public List<Match> getMatches() {
        return new ArrayList<>(matches.values());
    }

    public void updateMatchStatus(String matchId, MatchStatus matchStatus) {
        Match match = matches.get(matchId);
        if (match != null) {
            match.setMatchStatus(matchStatus);
        }
    }
}
