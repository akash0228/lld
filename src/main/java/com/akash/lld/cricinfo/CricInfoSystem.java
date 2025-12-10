package com.akash.lld.cricinfo;

import java.util.List;

public class CricInfoSystem {
    private final MatchService matchService;
    private final ScoreCardService scoreCardService;

    public CricInfoSystem() {
        matchService = MatchService.getInstance();
        scoreCardService = ScoreCardService.getInstance();
    }

    public void addMatch(Match match) {
        matchService.addMatch(match);
    }

    public Match getMatch(String matchId) {
        return matchService.getMatch(matchId);
    }

    public List<Match> getAllMatches() {
        return matchService.getMatches();
    }

    public void updateMatchStatus(String matchId, MatchStatus matchStatus) {
        matchService.updateMatchStatus(matchId, matchStatus);
    }

    public void createScoreCard(Match match) {
        scoreCardService.createScoreCard(match);
    }

    public ScoreCard getScoreCard(String scoreCradId) {
        return scoreCardService.getScoreCard(scoreCradId);
    }

    public void updateScoreCard(String scoreCardId, String teamId, int score) {
        scoreCardService.updateScore(scoreCardId, teamId, score);
    }

    public void addInnings(String scoreCardId, Innings innings) {
        scoreCardService.addInnings(scoreCardId, innings);
    }
}
