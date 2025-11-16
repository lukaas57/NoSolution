package org.example;

import java.awt.*;

public class Button {

    private int x, y;
    private int centerX, centerY;
    private int height, width;

    Button() {
        x = 0;
        y = 0;

        width = 50;
        height = 50;

        calculateCenterX();
        calculateCenterY();
    }

    Button(int x, int y, boolean centered) {

        width = 50;
        height = 50;

        if (centered) {
            this.centerX = x;
            this.centerY = y;

            calculateX();
            calculateY();

        } else {
            this.x = x;
            this.y = y;

            calculateCenterX();
            calculateCenterY();
        }
    }

    private void calculateX() {
        x = centerX - width / 2;
    }

    private void calculateY() {
        y = centerY - height / 2;
    }

    private void calculateCenterX() {
        this.centerX = x + width / 2;
    }

    private void calculateCenterY() {
        this.centerY = y + height / 2;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
        calculateCenterX();
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
        calculateCenterY();
    }

    public int getCenterX() {
        return centerX;
    }

    public void setCenterX(int centerX) {
        this.centerX = centerX;
        calculateX();
    }

    public int getCenterY() {
        return centerY;
    }

    public void setCenterY(int centerY) {
        this.centerY = centerY;
        calculateY();
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
        calculateCenterY();
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
        calculateCenterX();
    }

    public void setSize(int width, int height) {
        this.width = width;
        this.height = height;
        calculateCenterX();
        calculateCenterY();
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
        calculateCenterX();
        calculateCenterY();
    }

    public void setCenterPosition(int x, int y) {
        centerX = x;
        centerY = y;
        calculateX();
        calculateY();
    }

    public void draw(String text, Color color, boolean fill, Graphics2D g) {

        g.setColor(color);

        if (fill)
            g.fillRect(x, y, width, height);
        else
            g.drawRect(x, y, width, height);

        if (text != null) {
            g.setColor(Color.black);
            FontMetrics fm = g.getFontMetrics();
            int textWidth = fm.stringWidth(text);
            int textHeight = fm.getAscent();
            g.drawString(text, centerX - textWidth / 2, centerY + textHeight / 2);
        }

    }

    public boolean contains(int mouseX, int mouseY) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }


}
