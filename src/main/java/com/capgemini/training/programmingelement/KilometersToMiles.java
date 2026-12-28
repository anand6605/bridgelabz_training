package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Converts distance from kilometers to miles.
 *
 * @author Anand
 * @since 28-12-2026
 */
public class KilometersToMiles {
    private static final double KM_TO_MILES_FACTOR = 0.621371;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter distance in kilometers: ");
        double kilometers = scanner.nextDouble();

        double miles = kilometers * KM_TO_MILES_FACTOR;
        System.out.println("Distance in miles = " + miles);

        scanner.close();
    }
}
