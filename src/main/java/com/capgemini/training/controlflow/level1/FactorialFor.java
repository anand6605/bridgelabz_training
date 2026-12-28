package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Finds the factorial of a natural number using a for loop.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class FactorialFor {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Check for natural number
        if (number >= 1) {
            long factorial = 1;

            // Compute factorial using for loop
            for (int counter = 1; counter <= number; counter++) {
                factorial *= counter;
            }

            System.out.println("Factorial of " + number + " is " + factorial);
        } else {
            System.out.println("Please enter a natural number.");
        }

        input.close();
    }
}
