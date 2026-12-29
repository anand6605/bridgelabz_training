package com.capgemini.training.methods.level1;

import java.util.Scanner;

/**
 * Computes the number of rounds an athlete must run in a triangular park to complete 5 km.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class TriangularParkRounds {
    public static double calculateRounds(double side1, double side2, double side3) {
        double perimeter = side1 + side2 + side3;
        double targetDistanceMeters = 5000.0;
        return targetDistanceMeters / perimeter;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter side 1 (in meters): ");
        double side1 = input.nextDouble();
        System.out.print("Enter side 2 (in meters): ");
        double side2 = input.nextDouble();
        System.out.print("Enter side 3 (in meters): ");
        double side3 = input.nextDouble();

        double rounds = calculateRounds(side1, side2, side3);
        System.out.println("The total number of rounds to complete 5 km is " + rounds);

        input.close();
    }
}
