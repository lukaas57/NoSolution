package org.example;

import java.awt.*;
import java.util.HashSet;
import java.util.Set;

public class NumberButtons {

    private int x, y;
    private int spacing;
    private Set<NumberButton> buttons;

    NumberButtons() {
        buttons = new HashSet<>();
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setPosition(int x, int y){
        this.x = x;
        this.y = y;
    }

    public int getSpacing() {
        return spacing;
    }

    public void setSpacing(int spacing) {
        this.spacing = spacing;
    }

    public Set<NumberButton> getButtons() {
        return buttons;
    }

    public void setButtons(Set<NumberButton> buttons) {
        this.buttons = buttons;
    }

    public void generateNumbers(int count, int endValue) {
        buttons.clear();
        Set<Integer> numbers = new HashSet<>();

        while (numbers.size() < count) {
            numbers.add(Utils.generateRandomNumber(endValue));
        }

        for (int num : numbers) {
            buttons.add(new NumberButton(num));
        }
    }

    public void draw(Color color, boolean fill, Graphics2D g) {
        int counter = 0;
        for (NumberButton nb : buttons) {
            nb.setSize(30, 30);
            nb.setPosition(x + (spacing * counter), y);
            nb.draw(color, fill, g);
            counter++;
        }
    }

    public void drawCentered(Color color, boolean fill, Graphics2D g){
        int buttonWidth = 30;
        int buttonHeight = 30;
        int count = buttons.size();

        int totalWidth = count * buttonWidth + (count - 1) * spacing;
        int startX = x - totalWidth / 2;

        int counter = 0;
        for (NumberButton nb : buttons){
            int posX = startX + counter * (buttonWidth + spacing);
            nb.setSize(buttonWidth, buttonHeight);
            nb.setPosition(posX, y);
            nb.draw(color, fill, g);
            counter++;
        }
    }
}
