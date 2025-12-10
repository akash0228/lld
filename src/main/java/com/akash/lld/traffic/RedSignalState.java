package com.akash.lld.traffic;

public class RedSignalState implements SignalState {
    @Override
    public String getName() {
        return "RED";
    }

    @Override
    public void handle(TrafficLight light, TrafficSignalController controller, Direction direction) {
        System.out.println("Direction: "+direction+" | State: RED");
        int duration = controller.getSignalDuration(direction, this);
        // After RED, move to next direction's GREEN
        Direction nextDirection = controller.getNextDirection(direction);
        controller.scheduleStateChange(controller.getTrafficLight(nextDirection), nextDirection, new GreenSignalState(), duration);
    }
}
