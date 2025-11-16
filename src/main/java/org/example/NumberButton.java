package org.example;

import java.awt.*;

public class NumberButton extends Button {
    private int number;

    NumberButton(int number){
        super();
        this.number = number;
    }

    NumberButton(int x, int y, boolean centered, int number) {
        super(x, y, centered);
        this.number = number;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }


    public void updateNumber(int value){
        this.number += value;
    }

    public void draw(Color color, boolean fill, Graphics2D g) {
        super.draw(Integer.toString(number), color, fill, g);
    }


}
