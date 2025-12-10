package com.akash.lld.elevator.states;

import com.akash.lld.elevator.Lift;

public abstract class LiftState {
    protected Lift lift;

    public LiftState(Lift lift){
        this.lift = lift;
    }

    public abstract char getDirection();
    public abstract int getTimeToReachFloor(int floor, char direction);
    public  int countPeople(int floor, char direction){
        return 0;
    }
    public void tick(){}
}
