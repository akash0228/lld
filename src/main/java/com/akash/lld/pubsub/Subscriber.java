package com.akash.lld.pubsub;

public interface Subscriber {
    void consume(Message message);
}
