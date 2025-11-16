package org.example;

import java.util.Set;

public class Utils {

    public static int generateRandomNumber(int endValue){
        int num = (int)(Math.random()*endValue);
        if (num == 0){
            return 1;
        }
        return num;
    }

    public static void generateNumberButtons(Set<NumberButton> numberButtons, int count){
        numberButtons.clear();
    }
}
