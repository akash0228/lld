package com.akash.lld.traffic;

public class GreenSignalState implements SignalState {
    @Override
    public String getName() {
        return "GREEN";
    }

    @Override
    public void handle(TrafficLight light, TrafficSignalController controller, Direction direction) {
        System.out.println("Direction: "+direction+" | State: GREEN");
        int duration = controller.getSignalDuration(direction, this);
        controller.scheduleStateChange(light, direction, new YellowSignalState(), duration);
    }
}
