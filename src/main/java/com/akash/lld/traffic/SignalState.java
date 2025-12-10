package com.akash.lld.traffic;

public interface SignalState {
    String getName();
    void handle(TrafficLight light, TrafficSignalController controller, Direction direction);
}
