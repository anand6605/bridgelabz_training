package com.capgemini.training.builtin_functions.functions;

import java.util.Scanner;

/**
 * Generates and prints the Fibonacci sequence up to a specified number of terms.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class FibonacciGenerator {
    public static void printFibonacci(int terms) {
        if (terms <= 0) {
            System.out.println("Please enter a positive number of terms.");
            return;
        }
        long a = 0, b = 1;
        System.out.print("Fibonacci sequence: ");
        for (int i = 1; i <= terms; i++) {
            System.out.print(a + (i < terms ? " " : ""));
            long next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of terms: ");
        int terms = input.nextInt();

        printFibonacci(terms);

        input.close();
    }
}
