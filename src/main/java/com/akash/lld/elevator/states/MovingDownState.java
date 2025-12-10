package com.akash.lld.elevator.states;

import com.akash.lld.elevator.Lift;

public class MovingDownState extends LiftState{
    public MovingDownState(Lift lift) {
        super(lift);
    }

    @Override
    public char getDirection() {
        return 'D';
    }

    @Override
    public int getTimeToReachFloor(int floor, char direction) {
        int peopleCount = countPeople(floor, direction);

        if (direction != getDirection() || floor > lift.getCurrentFloor())
            return -1;

        return lift.getCurrentFloor() - floor;
    }

    @Override
    public int countPeople(int floor, char direction) {
        if(direction != getDirection())
            return 0;

        int count = 0;
        for(int key : lift.outgoingRequestsCount.keySet()){
            if(key < floor){
                count+=lift.outgoingRequestsCount.get(key);
            }
        }
        return count;
    }

    @Override
    public void tick() {
        //remove old floor
        lift.incomingRequests.remove(lift.getCurrentFloor());

        //check if idle state has been achieved
        if (lift.incomingRequests.isEmpty() && lift.outgoingRequestsCount.isEmpty())
            return;

        lift.setCurrentFloor(lift.getCurrentFloor()-1);
        lift.outgoingRequestsCount.remove(lift.getCurrentFloor());
    }
}
