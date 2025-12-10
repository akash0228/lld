package com.akash.lld.ratelimiter.strategies;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

public class SlidingWindowRateLimiterStrategy implements RateLimiterStrategy {
    private final int maxRequests;
    private final long windowSizeInMillis;
    final Map<String, Queue<Long>> requestTimeStamps;

    public SlidingWindowRateLimiterStrategy(int maxRequests, long windowSizeInMillis){
        this.maxRequests = maxRequests;
        this.windowSizeInMillis = windowSizeInMillis;
        this.requestTimeStamps = new HashMap<>();
    }

    @Override
    public boolean allowRequest(String clientId) {
        long currentTime = System.currentTimeMillis();
        requestTimeStamps.putIfAbsent(clientId, new LinkedList<>());

        Queue<Long> clientTimeStamps = requestTimeStamps.get(clientId);
        while (!clientTimeStamps.isEmpty() && currentTime - clientTimeStamps.peek() > windowSizeInMillis){
            clientTimeStamps.poll();
        }

        if(clientTimeStamps.size() < maxRequests){
            clientTimeStamps.add(currentTime);
            return true;
        }

        return false;
    }
}
