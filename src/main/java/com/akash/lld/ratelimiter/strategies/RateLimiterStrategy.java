package com.akash.lld.ratelimiter.strategies;

public interface RateLimiterStrategy {
    boolean allowRequest(String clientId);
}
