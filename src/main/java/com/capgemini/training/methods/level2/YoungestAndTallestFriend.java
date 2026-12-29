package com.capgemini.training.methods.level2;

import java.util.Scanner;

/**
 * Finds the youngest and tallest among Amar, Akbar, and Anthony using arrays and methods.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class YoungestAndTallestFriend {
    public static int findYoungestIndex(int[] ages) {
        int minIdx = 0;
        for (int i = 1; i < ages.length; i++) {
            if (ages[i] < ages[minIdx]) {
                minIdx = i;
            }
        }
        return minIdx;
    }

    public static int findTallestIndex(double[] heights) {
        int maxIdx = 0;
        for (int i = 1; i < heights.length; i++) {
            if (heights[i] > heights[maxIdx]) {
                maxIdx = i;
            }
        }
        return maxIdx;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[3];
        double[] heights = new double[3];

        for (int i = 0; i < 3; i++) {
            System.out.print("Enter age of " + names[i] + ": ");
            ages[i] = input.nextInt();
            System.out.print("Enter height (cm) of " + names[i] + ": ");
            heights[i] = input.nextDouble();
        }

        System.out.println("Youngest friend: " + names[findYoungestIndex(ages)]);
        System.out.println("Tallest friend: " + names[findTallestIndex(heights)]);

        input.close();
    }
}
