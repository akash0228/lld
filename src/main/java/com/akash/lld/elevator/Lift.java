package com.akash.lld.elevator;

import com.akash.lld.elevator.states.*;

import java.util.HashMap;
import java.util.HashSet;

public class Lift {
    int currentFloor;
    int floors;
    int capacity;

    public HashSet<Integer> incomingRequests;
    public HashMap<Integer, Integer> outgoingRequestsCount;

    private LiftState movingUpState, movingDownState, idleState, movingUpToPickFirst, movingDownToPickFirst, currentState;

    public Lift(int floors, int capacity){
        this.floors = floors;
        this.capacity = capacity;
        movingDownState = new MovingDownState(this);
        movingUpState = new MovingUpState(this);
        movingDownToPickFirst = new MovingDownToPickFirstState(this);
        movingUpToPickFirst = new MovingUpToPickFirstState(this);
        idleState = new IdleState(this);
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public int getFloors() {
        return floors;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCurrentFloor(int floor){
        this.currentFloor = floor;
    }

    public int getTimeToReachFloor(int floor, char direction){
        return currentState.getTimeToReachFloor(floor, direction);
    }

    public int countPeople(int floor, char direction){
        return currentState.countPeople(floor, direction);
    }

    public char getMoveDirection(){
        return currentState.getDirection();
    }

    public void tick(){
        currentState.tick();
        if(outgoingRequestsCount.isEmpty() && incomingRequests.isEmpty()){
            setState('I');
        }
    }

    public void setState(char direction){
        switch (direction){
            case 'I':
                currentState = idleState;
                break;
            case 'U':
                currentState = movingUpState;
                break;
            case 'D':
                currentState = movingDownState;
                break;
        }
    }

    public int getCurrentPeopleCount(){
        int count = 0;
        for(int key : outgoingRequestsCount.keySet())
            count+=outgoingRequestsCount.get(count);
        return count;
    }

    public void addIncomingRequest(int floor, char direction){
        incomingRequests.add(floor);
    }

    public void addOutGoingRequest(int floor, char direction){
        outgoingRequestsCount.put(floor, outgoingRequestsCount.getOrDefault(floor, 0)+1);
    }
}
