package com.capgemini.training.methods.level2;

import java.util.Scanner;

/**
 * Finds the sum of n natural numbers using recursion and compares with n*(n+1)/2.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class SumNaturalRecursive {
    public static int sumRecursive(int n) {
        if (n <= 1) {
            return n;
        }
        return n + sumRecursive(n - 1);
    }

    public static int sumFormula(int n) {
        return n * (n + 1) / 2;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int n = input.nextInt();

        if (n < 1) {
            System.out.println("Not a natural number. Exiting.");
            input.close();
            return;
        }

        int recSum = sumRecursive(n);
        int formSum = sumFormula(n);

        System.out.println("Sum using recursion: " + recSum);
        System.out.println("Sum using formula: " + formSum);
        System.out.println("Both results match: " + (recSum == formSum));

        input.close();
    }
}
