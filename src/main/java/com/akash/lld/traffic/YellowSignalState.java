package com.akash.lld.traffic;

public class YellowSignalState implements SignalState {
    @Override
    public String getName() {
        return "YELLOW";
    }

    @Override
    public void handle(TrafficLight light, TrafficSignalController controller, Direction direction) {
        System.out.println("Direction: "+direction+" | State: YELLOW");
        int duration = controller.getSignalDuration(direction, this);
        controller.scheduleStateChange(light, direction, new YellowSignalState(), duration);
    }
}
