package com.akash.lld.elevator.states;

import com.akash.lld.elevator.Lift;

public class MovingDownToPickFirstState extends LiftState {


    public MovingDownToPickFirstState(Lift lift) {
        super(lift);
    }

    @Override
    public char getDirection() {
        return 'D';
    }

    @Override
    public int getTimeToReachFloor(int floor, char direction) {
        int nextStop = nextStop();
        if(direction != 'U' || floor < nextStop)
            return -1;

        if (nextStop<0) nextStop=floor;

        return lift.getCurrentFloor() - nextStop + floor - nextStop;
    }

    @Override
    public void tick() {
        lift.setCurrentFloor(lift.getCurrentFloor()-1);
        int nextFloor = nextStop();
        if(lift.getCurrentFloor() == nextFloor)
            lift.setState('U');
    }

    private int nextStop() {
        int nextStop = -1;
        for(int floor : lift.incomingRequests){
            if(nextStop<0 || nextStop>floor) nextStop = floor;
        }
        return nextStop;
    }
}
