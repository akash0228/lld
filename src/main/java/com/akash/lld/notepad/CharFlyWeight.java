package com.akash.lld.notepad;

public class CharFlyWeight {
    private char ch;
    private String fontName;
    private int fontSize;
    private boolean isBold, isItalic;

    public CharFlyWeight(char ch, String fontName, int fontSize, boolean isBold, boolean isItalic){
        this.ch = ch;
        this.fontName = fontName;
        this.fontSize = fontSize;
        this.isBold = isBold;
        this.isItalic = isItalic;
    }

    public char getChar() {
        return ch;
    }

    public String getCharAndStyle(){
        return ch+"-"+fontName+"-"+fontSize+"-"+isBold+"-"+isItalic;
    }
}
