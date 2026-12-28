package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Checks for a natural number and computes the sum of n natural numbers using the formula.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class SumOfNaturalNumbers {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check if it is a natural number (positive integer)
        if (number >= 1) {
            int sum = number * (number + 1) / 2;
            System.out.println("The sum of " + number + " natural numbers is " + sum);
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }

        input.close();
    }
}
