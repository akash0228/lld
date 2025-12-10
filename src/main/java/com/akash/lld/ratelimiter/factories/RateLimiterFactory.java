package com.akash.lld.ratelimiter.factories;

import com.akash.lld.ratelimiter.strategies.FixedWindowRateLimiterStrategy;
import com.akash.lld.ratelimiter.strategies.RateLimiterStrategy;
import com.akash.lld.ratelimiter.strategies.SlidingWindowRateLimiterStrategy;

public class RateLimiterFactory {
    public static RateLimiterStrategy createRateLimiter(String type, int maxRequests, long windowSizeInMillis){
        switch (type.toLowerCase()) {
            case "fixed":
                return new FixedWindowRateLimiterStrategy(maxRequests, windowSizeInMillis);
            case "sliding":
                return new SlidingWindowRateLimiterStrategy(maxRequests, windowSizeInMillis);
            default:
                throw new IllegalArgumentException("Unknown rate limiter type");
        }
    }
}
