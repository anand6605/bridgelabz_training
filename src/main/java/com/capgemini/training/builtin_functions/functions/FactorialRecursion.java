package com.capgemini.training.builtin_functions.functions;

import java.util.Scanner;

/**
 * Calculates the factorial of a non-negative integer using recursion.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class FactorialRecursion {
    public static int getInput(Scanner input) {
        System.out.print("Enter a non-negative integer: ");
        return input.nextInt();
    }

    public static long factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    public static void displayResult(int n, long result) {
        System.out.println("Factorial of " + n + " is: " + result);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = getInput(input);
        if (n < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            displayResult(n, factorial(n));
        }

        input.close();
    }
}
