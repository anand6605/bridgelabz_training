package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Finds the sum of numbers until the user enters 0 or a negative number using while(true) and break.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class SumUntilZeroOrNegative {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Initialize total
        double total = 0.0;

        // Infinite while loop with break on 0 or negative
        while (true) {
            System.out.print("Enter a positive number (0 or negative to stop): ");
            double value = input.nextDouble();

            if (value <= 0.0) {
                break;
            }
            total += value;
        }

        // Display total sum
        System.out.println("The total sum is " + total);

        input.close();
    }
}
