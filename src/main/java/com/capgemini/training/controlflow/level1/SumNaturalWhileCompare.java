package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Computes the sum of n natural numbers using a while loop and compares with n*(n+1)/2.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class SumNaturalWhileCompare {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read number
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Check for natural number
        if (number >= 1) {
            // Compute using formula
            int formulaSum = number * (number + 1) / 2;

            // Compute using while loop
            int loopSum = 0;
            int counter = 1;
            while (counter <= number) {
                loopSum += counter;
                counter++;
            }

            // Display and compare results
            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using while loop: " + loopSum);
            System.out.println("Are both results equal? " + (formulaSum == loopSum));
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }

        input.close();
    }
}
