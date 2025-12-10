package com.akash.lld.foodordering.models;

public class Rating {
    int sum;
    int count;

    public void add(int rating){
        sum+=rating;
        count++;
    }

    public double getAverageRating(){
        return sum/(count*1.0);
    }
}
