package com.akash.lld.ratelimiter.managers;

import com.akash.lld.ratelimiter.factories.RateLimiterFactory;
import com.akash.lld.ratelimiter.strategies.RateLimiterStrategy;

public class RateLimitManager {
    private static RateLimitManager instance;
    private RateLimiterStrategy rateLimiterStrategy;

    private RateLimitManager(){
        this.rateLimiterStrategy = RateLimiterFactory.createRateLimiter("fixed", 100, 6000);
    }

    public static RateLimitManager getInstance() {
        if (instance == null){
            synchronized (RateLimitManager.class){
                if(instance == null){
                    instance = new RateLimitManager();
                }
            }
        }

        return instance;
    }

    public boolean allowRequest(String clientId){
        return rateLimiterStrategy.allowRequest(clientId);
    }
}
