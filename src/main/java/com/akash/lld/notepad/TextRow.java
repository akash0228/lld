package com.akash.lld.notepad;

import java.util.ArrayList;
import java.util.List;

public class TextRow {
    ArrayList<CharFlyWeight> data;

    public void addCharacter(CharFlyWeight charFlyWeight, int column){
        data.add(column, charFlyWeight);
    }

    public CharFlyWeight getCharFlyWeight(int column){
        return data.get(column);
    }

    public List<CharFlyWeight> readLine(){
        return data;
    }

    public boolean deleteCharacter(int column){

        if(column >= data.size())
            return false;

        data.remove(column);

        return true;
    }
}
