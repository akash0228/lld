package com.akash.lld.notepad;

import java.util.ArrayList;

public class Solution {
    ArrayList<TextRow> rows;

    public void addCharacter(CharFlyWeight charFlyWeight, int column, int row) {
        rows.get(row).addCharacter(charFlyWeight, column);
    }

    public String getStyle(int row, int column) {
        return rows.get(row).getCharFlyWeight(column).getCharAndStyle();
    }

    public String readLine(int row) {
        StringBuilder sb = new StringBuilder();
        rows.get(row).readLine().forEach(charFlyWeight -> {
            sb.append(charFlyWeight.getChar());
        });

        return sb.toString();
    }

    public boolean deleteCharacter(int row, int column) {
        return rows.get(row).deleteCharacter(column);
    }
}
