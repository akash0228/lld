package com.akash.lld.pubsub;

public class Publisher {
    private final String id;
    private final Broker broker;


    public Publisher(String id, Broker broker) {
        this.id = id;
        this.broker = broker;
    }

    public void publish(String topicName, String payload){
        broker.publish(topicName, new Message(payload));
    }

    public String getId() {
        return id;
    }
}
