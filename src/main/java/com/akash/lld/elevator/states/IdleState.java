package com.akash.lld.elevator.states;

import com.akash.lld.elevator.Lift;

public class IdleState extends LiftState {
    public IdleState(Lift lift) {
        super(lift);
    }

    @Override
    public char getDirection() {
        return 'I';
    }

    @Override
    public int getTimeToReachFloor(int floor, char direction) {
        return Math.abs(floor-lift.getCurrentFloor());
    }
}
