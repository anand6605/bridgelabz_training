package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Finds the factorial of a positive integer using a while loop.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class FactorialWhile {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check for positive integer
        if (number >= 1) {
            long factorial = 1;
            int counter = 1;

            // Compute factorial using while loop
            while (counter <= number) {
                factorial *= counter;
                counter++;
            }

            System.out.println("Factorial of " + number + " is " + factorial);
        } else {
            System.out.println("Please enter a positive integer.");
        }

        input.close();
    }
}
