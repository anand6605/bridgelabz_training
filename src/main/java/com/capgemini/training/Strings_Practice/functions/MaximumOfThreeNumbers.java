package com.capgemini.training.builtin_functions.functions;

import java.util.Scanner;

/**
 * Takes three integer inputs and finds the maximum using modular functions.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class MaximumOfThreeNumbers {
    public static int readInteger(Scanner input, String prompt) {
        System.out.print(prompt);
        return input.nextInt();
    }

    public static int findMaximum(int a, int b, int c) {
        int max = a;
        if (b > max) {
            max = b;
        }
        if (c > max) {
            max = c;
        }
        return max;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num1 = readInteger(input, "Enter first number: ");
        int num2 = readInteger(input, "Enter second number: ");
        int num3 = readInteger(input, "Enter third number: ");

        System.out.println("Maximum number: " + findMaximum(num1, num2, num3));

        input.close();
    }
}
