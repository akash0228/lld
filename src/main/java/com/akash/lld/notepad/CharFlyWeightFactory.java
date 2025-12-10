package com.akash.lld.notepad;

import java.util.HashMap;

public class CharFlyWeightFactory {
    HashMap<String, CharFlyWeight> map;

    public CharFlyWeight createStyle(char ch, String fontName, int fontSize, boolean isBold, boolean isItalic){
        String style = ch+"-"+fontName+"-"+fontSize+"-"+isBold+"-"+isItalic;
        if(!map.containsKey(style)){
            CharFlyWeight charFlyWeight = new CharFlyWeight(ch, fontName, fontSize, isBold, isItalic);
            map.put(charFlyWeight.getCharAndStyle(), charFlyWeight);
        }
        return map.get(style);
    }
}
