package com.capgemini.training.methods.level1;

import java.util.Scanner;

/**
 * Finds the sum of n natural numbers using a loop inside a method.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class SumOfNaturalNumbers {
    public static int calculateSum(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int n = input.nextInt();

        if (n >= 1) {
            System.out.println("The sum of " + n + " natural numbers is " + calculateSum(n));
        } else {
            System.out.println("Please enter a natural number (>= 1).");
        }

        input.close();
    }
}
