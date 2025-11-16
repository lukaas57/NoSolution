package org.example;


import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class GamePanel extends JPanel implements MouseListener {

    boolean gameIsRunning = true;
    boolean win = false;

    boolean showHowToPlay = true;

    //target, current
    private NumberButton targetNumber;
    private NumberButton currentNumber;
    private Button noSolution;

    //numbers to use
    private NumberButtons numberButtons;

    //score
    private int level = 0;
    private int streak;
    private int score;
    private int stepsCounter;

    //data manager
//    DataManager dm;

    //best steps solution
    int bestSolution;

    //no solution color
    Color noSolColor = Color.orange;

    GamePanel() {
        setPreferredSize(new Dimension(800, 600));
        setBackground(Color.darkGray);
        addMouseListener(this);
//        dm = new DataManager();
        startNewGame();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame((Graphics2D) g);
    }


    //game methods

    private void drawGame(Graphics2D g) {

        //TODO: add color to button class
        Color currentColor;
        if (currentNumber.getNumber() == targetNumber.getNumber()) {
            currentColor = Color.GREEN;
        } else if (currentNumber.getNumber() > targetNumber.getNumber()) {
            currentColor = Color.RED;
        } else {
            currentColor = Color.GRAY;
        }

        //no solution button
        g.setFont(new Font("Arial", Font.BOLD, 20));
        noSolution.setSize(150,50);
        noSolution.setPosition(800 - noSolution.getWidth() - 20, 10);
        noSolution.draw("NO SOLUTION", noSolColor, true, g);
        noSolColor = Color.orange;

        //how to play text
        if (showHowToPlay) {
            g.setColor(Color.orange);
            g.drawString("Click to combine numbers to reach the target number.", (getWidth() - g.getFontMetrics().stringWidth("Click to combine numbers to reach the target number.")) / 2, 575);
            g.drawString("If there is no solution press this button ------->", (getWidth() - g.getFontMetrics().stringWidth("If there is no solution press this button ------->")) / 2, 40);
            g.setColor(new Color(255,69,0));
            g.drawString("Gain streak for solutions with least steps possible.", (getWidth() - g.getFontMetrics().stringWidth("Gain streak for solutions with least steps possible.")) / 2, getHeight()/2 + 100);
            g.setColor(Color.magenta);
            g.drawString("Score = 5 + level * streak", (getWidth() - g.getFontMetrics().stringWidth("Score = 5 + level * streak")) / 2, getHeight()/2 - 85);
            g.setColor(Color.lightGray);
            g.drawString("Level >= 20 highest difficulty", (getWidth() - g.getFontMetrics().stringWidth("Level >= 20 highest difficulty")) / 2, getHeight()/2 - 60);
        }
        //level
        g.setColor(Color.lightGray);
        g.drawString("Level:   " + level, 10,20);

        //streak
        g.setColor(new Color(255,69,0));
        g.drawString("Streak: " + streak, 10,45);

        //score
        g.setColor(Color.magenta);
        g.drawString("Score:  " + score, 10, 70);

        //stats
//        g.setColor(Color.gray);
//        g.drawString("High score: " + dm.getHighScore(), 10, 405);
//        g.drawString("Highest level: " + dm.getHighestLevel(), 10, 430);
//        g.drawString("Highest streak: " + dm.getHighestStreak(), 10, 455);
//        g.drawString("Wins: " + dm.getWins(), 10, 480);
//        g.drawString("Loses: " + dm.getLoses(), 10, 505);
//        g.drawString("Win rate: " + String.format("%.1f", dm.getWinPercent()) + "%", 10, 530);

        //steps counter
        g.setColor(Color.lightGray);
        String s2 = "Steps: " + stepsCounter;
        FontMetrics f = g.getFontMetrics();
        int textWidth = f.stringWidth(s2);
        g.drawString(s2, (getWidth() - textWidth) / 2, getHeight() / 2 + 175);

        //current number
        currentNumber.setSize(30, 30);
        currentNumber.setCenterPosition(400, 300);
        currentNumber.draw(currentColor, true, g);

        //target number
        g.setColor(Color.red);
        g.drawString("Target", (getWidth() - g.getFontMetrics().stringWidth("Target")) / 2, 125);
        targetNumber.setSize(30, 30);
        targetNumber.setCenterPosition(400, 150);
        targetNumber.draw(Color.red, true, g);

        //number buttons
        numberButtons.setSpacing(20);
        numberButtons.setPosition(400, 500);
        numberButtons.drawCentered(Color.orange, true, g);

        //end text
        String message = "Best solution: " + bestSolution + " steps";
        if (bestSolution == Solutions.NO_SOLUTION)
            message = "There was no solution!";
        else if (bestSolution == 1)
            message = "Best solution: " + bestSolution + " step";

        if (win && !gameIsRunning){
            g.setColor(Color.green);
            g.drawString(message, (getWidth() - g.getFontMetrics().stringWidth(message)) / 2, 400);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            FontMetrics fm = g.getFontMetrics();
            textWidth = fm.stringWidth("You won!");
            g.drawString("You won!", (getWidth() - textWidth) / 2, getHeight() / 2 - 65);
        }
        if (!win && !gameIsRunning){
            g.setColor(Color.red);
            g.drawString(message, (getWidth() - g.getFontMetrics().stringWidth(message)) / 2, 400);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            FontMetrics fm = g.getFontMetrics();
            textWidth = fm.stringWidth("You failed!");
            g.drawString("You failed!", (getWidth() - textWidth) / 2, getHeight() / 2 - 65);
        }

    }

    private void startNewGame() {
        //difficulty per level
        int targetNumValue = 10;
        int cardEndValue = 5;
        int cardCount = 1;

        if (level == 2){
            targetNumValue = 20;
            cardEndValue = 8;
            cardCount = 2;
        } else if (level >= 3 && level < 5){
            targetNumValue = 50;
            cardEndValue = 10;
            cardCount = 3;
        } else if (level >= 5 && level < 10){
            targetNumValue = 100;
            cardEndValue = 15;
            cardCount = 4;
        } else if (level >= 10 && level < 15){
            targetNumValue = 200;
            cardEndValue = 25;
            cardCount = 5;
        } else if (level >= 15 && level < 20){
            targetNumValue = 500;
            cardEndValue = 100;
            cardCount = 5;
        } else if (level >= 19){
            targetNumValue = 1000;
            cardEndValue = 250;
            cardCount = 7;
        }

        targetNumber = new NumberButton(Utils.generateRandomNumber(targetNumValue));
        currentNumber = new NumberButton(0);
        stepsCounter = 0;
        noSolution = new Button();

        level++;

        gameIsRunning = true;
        win = false;

        numberButtons = new NumberButtons();
        numberButtons.generateNumbers(cardCount, cardEndValue);

        Solutions solver = new Solutions();
        bestSolution = solver.getBestSolution(targetNumber.getNumber(), numberButtons.getButtons());

        repaint();
    }

    private void update() {

        if (gameIsRunning) {
            if (targetNumber.getNumber() == currentNumber.getNumber()) {
                win();
            }

            if (targetNumber.getNumber() < currentNumber.getNumber()) {
                lose();
            }
        } else {
            if (bestSolution == Solutions.NO_SOLUTION){
                noSolColor = Color.green;
                win();
            } else {
                noSolColor =Color.red;
                lose();
            }
        }

//        dm.updateData(streak, level, score);
        repaint();
    }

    public void win() {
        gameIsRunning = false;
        win = true;
//        dm.addWin();

        score += 5 + level * streak; //zatial takto

        if (stepsCounter == bestSolution || stepsCounter == 0) {
            streak++;
        } else {
            streak = 0;
        }

        System.out.println("You won!");

    }

    public void lose() {
        gameIsRunning = false;
        win = false;
//        dm.addLose();

        level = 0;
        score = 0;
        streak = 0;

        System.out.println("You failed!");
    }

    //mouse
    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {
        int mx = e.getX();
        int my = e.getY();

        if (showHowToPlay)
            showHowToPlay = false;

        if (gameIsRunning) {
            for (NumberButton nb : numberButtons.getButtons()) {
                if (nb.contains(mx, my)) {
                    currentNumber.updateNumber(nb.getNumber());
                    stepsCounter++;
                    update();
                }
            }

            if (noSolution.contains(mx, my)) {
                gameIsRunning = false;
                update();
            }

        } else {
            startNewGame();
        }

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}

