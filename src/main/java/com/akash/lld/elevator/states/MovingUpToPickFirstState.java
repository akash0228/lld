package com.akash.lld.elevator.states;

import com.akash.lld.elevator.Lift;

public class MovingUpToPickFirstState extends LiftState {

    public MovingUpToPickFirstState(Lift lift) {
        super(lift);
    }

    @Override
    public char getDirection() {
        return 'U';
    }

    @Override
    public int getTimeToReachFloor(int floor, char direction) {
        int nextStop = nextStop();
        if (direction != 'D' || floor > nextStop)
            return -1;
        return nextStop-lift.getCurrentFloor()+nextStop-floor;
    }

    private int nextStop() {
        int nextStop = -1;
        for(int floor : lift.incomingRequests){
            if(nextStop<floor) nextStop = floor;
        }
        return nextStop;
    }

    @Override
    public void tick() {
        lift.setCurrentFloor(lift.getCurrentFloor()+1);
        int nextFloor = nextStop();
        if (lift.getCurrentFloor() == nextFloor)
            lift.setState('D');
    }
}
