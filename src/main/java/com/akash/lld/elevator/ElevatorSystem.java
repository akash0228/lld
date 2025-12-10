package com.akash.lld.elevator;

public class ElevatorSystem {
    int floorsCount, liftCount, liftsCapacity;
    private Lift[] lifts;

    public void init(int floors, int lifts, int liftsCapacity){
        floorsCount=floors;
        liftCount=lifts;
        this.liftsCapacity=liftsCapacity;
        this.lifts = new Lift[liftCount];
        for(int i=0; i<liftCount; i++)
            this.lifts[i] = new Lift(floors, liftsCapacity);
    }

    public int requestLift(int floor, char direction){
        int liftIndex=-1,timeTaken=-1;
        for(int i=0; i<liftCount; i++){
            Lift lift = lifts[i];
            int time = lift.getTimeToReachFloor(floor, direction);
            if (time<0 || lift.countPeople(floor, direction)>=liftsCapacity)
                continue;
            if (timeTaken<0 || time<timeTaken){
                timeTaken=time;
                liftIndex=i;
            }

        }
        if(liftIndex>=0) lifts[liftIndex].addIncomingRequest(floor, direction);
        return liftIndex;
    }

    public void pressFloorButtonInLift(int liftIndex, int floor){
        Lift lift = lifts[liftIndex];
        lift.addOutGoingRequest(floor, lift.getMoveDirection());
    }

    public void tick(){
        for (int i=0; i<liftCount; i++)
            lifts[i].tick();
    }

    public String getLiftState(int liftIndex){
        if (liftIndex<0 || liftIndex>=liftCount) return "";
        Lift lift = lifts[liftIndex];

        return ""+lift.getCurrentFloor()+"-"+lift.getMoveDirection()+"-"+lift.getCurrentPeopleCount();
    }
}
