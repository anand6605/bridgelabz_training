package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Checks whether a number is positive, negative, or zero.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class NumberSignChecker {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check sign of the number
        if (number > 0) {
            System.out.println("positive");
        } else if (number < 0) {
            System.out.println("negative");
        } else {
            System.out.println("zero");
        }

        input.close();
    }
}
