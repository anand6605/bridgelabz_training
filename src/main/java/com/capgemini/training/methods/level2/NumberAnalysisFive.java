package com.capgemini.training.methods.level2;

import java.util.Scanner;

/**
 * Analyzes 5 numbers for sign and parity, and compares the first and last elements.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class NumberAnalysisFive {
    public static boolean isPositive(int number) {
        return number >= 0;
    }

    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    public static int compare(int number1, int number2) {
        if (number1 > number2) {
            return 1;
        } else if (number1 < number2) {
            return -1;
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[5];

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        for (int n : numbers) {
            if (isPositive(n)) {
                System.out.println(n + " is Positive and " + (isEven(n) ? "Even" : "Odd"));
            } else {
                System.out.println(n + " is Negative");
            }
        }

        int cmp = compare(numbers[0], numbers[numbers.length - 1]);
        if (cmp == 1) {
            System.out.println("First element is greater than last element.");
        } else if (cmp == -1) {
            System.out.println("First element is less than last element.");
        } else {
            System.out.println("First and last elements are equal.");
        }

        input.close();
    }
}
