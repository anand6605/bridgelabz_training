package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Converts user-entered distance in kilometers to miles using 1 mile = 1.6 km.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class KmToMilesInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter distance in km: ");
        double km = input.nextDouble();
        double miles = km / 1.6;

        System.out.println("The total miles is " + miles + " mile for the given " + km + " km");
        input.close();
    }
}
