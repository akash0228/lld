package com.akash.lld.cricinfo;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class ScoreCardService {
    private static ScoreCardService instance;
    private Map<String, ScoreCard> scoreCards;
    private final AtomicInteger scoreCardCount;


    private ScoreCardService() {
        this.scoreCards = new ConcurrentHashMap<>();
        this.scoreCardCount = new AtomicInteger(0);
    }

    public static synchronized ScoreCardService getInstance(){
        if (instance == null){
            instance = new ScoreCardService();
        }

        return instance;
    }

    public synchronized void createScoreCard(Match match) {
        String scoreCardId = generateScoreCardId(match.getMatchId());
        ScoreCard scoreCard = new ScoreCard(scoreCardId, match);
        scoreCards.put(scoreCardId, scoreCard);
    }

    public ScoreCard getScoreCard(String scoreCardId){
        return scoreCards.get(scoreCardId);
    }

    public void updateScore(String scoreCardId, String teamId, int score) {
        ScoreCard scoreCard = scoreCards.get(scoreCardId);
        if (scoreCard != null){
            scoreCard.updateScore(teamId, score);
        }
    }

    public void addInnings(String scoreCardId, Innings innings) {
        ScoreCard scoreCard = scoreCards.get(scoreCardId);
        if (scoreCard != null){
            scoreCard.addInning(innings);
        }
    }

    private String generateScoreCardId(String matchId) {
        int scorecardId = scoreCardCount.incrementAndGet();
        return "SC-" + matchId + "-" + String.format("%04d", scorecardId);
    }
}
