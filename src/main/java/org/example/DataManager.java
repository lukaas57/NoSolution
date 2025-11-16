package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class DataManager {

    private int highScore;
    private int highestLevel;
    private int highestStreak;
    private int wins;
    private int loses;
    private double winPercent;

    DataManager(){
        readData();
    }

    public int getHighScore() {
        return highScore;
    }

    public int getHighestLevel() {
        return highestLevel;
    }

    public int getHighestStreak() {
        return highestStreak;
    }

    public int getWins() {
        return wins;
    }

    public int getLoses() {
        return loses;
    }

    public double getWinPercent() {
        return winPercent;
    }

    public void readData(){
        try(Scanner sc = new Scanner(new File("data.txt"))){
            while (sc.hasNext()) {
                String name = sc.next();
                String value = sc.next();

                if (name.equals("highScore")) {
                    highScore = Integer.parseInt(value);
                } else if (name.equals("highestLevel")) {
                    highestLevel = Integer.parseInt(value);
                } else if (name.equals("highestStreak")) {
                    highestStreak = Integer.parseInt(value);
                } else if (name.equals("wins")) {
                    wins = Integer.parseInt(value);
                } else if (name.equals("loses")) {
                    loses = Integer.parseInt(value);
                } else if (name.equals("winPercent")) {
                    winPercent = Double.parseDouble(value);
                }
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public void saveData(){

        try (PrintWriter pw = new PrintWriter(new File("data.txt"))){
            pw.println("highScore " + highScore);
            pw.println("highestLevel " + highestLevel);
            pw.println("highestStreak " + highestStreak);
            pw.println("loses " + loses);
            pw.println("wins " + wins);
            pw.println("winPercent " + winPercent);

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

    }

    public void addWin(){
        wins++;
    }

    public void addLose(){
        loses++;
    }

    public void updateData(int streak, int level, int score){

        highestStreak = Math.max(streak, highestStreak);
        highestLevel = Math.max(level, highestLevel);
        highScore = Math.max(score, highScore);

        int totalGames = wins + loses;

        if (totalGames > 0) {
            winPercent =  (double) wins / totalGames * 100;
        } else {
            winPercent = 0;
        }

        saveData();
    }

}
