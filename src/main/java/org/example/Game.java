package org.example;

import javax.swing.*;

public class Game extends JFrame {

    GamePanel panel;

    Game(){
        panel = new GamePanel();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        add(panel);
        pack();
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
        setTitle("No solution");
    }

    public static void main(String[] args) {
        Game f = new Game();
    }
}
