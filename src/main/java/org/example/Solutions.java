package org.example;

import java.util.Arrays;
import java.util.Set;

public class Solutions {
    int[] numbers;
    int[] dp;
    public static final int NO_SOLUTION = Integer.MAX_VALUE;

    public int getBestSolution(int targetNum, Set<NumberButton> numbersSet) {
        setToArray(numbersSet);
        dp = new int[targetNum + 1];
        Arrays.fill(dp, NO_SOLUTION);
        dp[0] = 0;

        for (int i = 0; i <= targetNum; i++) {
            for (int j = 0; j < numbers.length; j++) {
                if (i - numbers[j] >= 0 && dp[i - numbers[j]] != NO_SOLUTION) {
                    dp[i] = Math.min(dp[i], dp[i - numbers[j]] + 1);
                }
            }
        }
        System.out.println("Best solution for target " + targetNum + " is: " + dp[targetNum]);
        return dp[targetNum];
    }

    private void setToArray(Set<NumberButton> numbersSet) {
        numbers = new int[numbersSet.size()];
        int i = 0;
        for (NumberButton n : numbersSet) {
            numbers[i] = n.getNumber();
            System.out.println("num: " + n.getNumber());
            i++;
        }
    }
}

