package com.akash.lld.traffic;

public class TrafficLight {
    private SignalState state;
    private final Direction direction;

    public TrafficLight(Direction direction) {
        this.direction = direction;
        this.state = new RedSignalState();
    }

    public void setState(SignalState signalState) {
        this.state = state;
    }

    public SignalState getState() {
        return state;
    }

    public Direction getDirection() {
        return direction;
    }

    public void handle(TrafficSignalController controller){
        state.handle(this, controller, direction);
    }
}
