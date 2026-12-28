package com.capgemini.training.programmingelement.level1;

/**
 * Converts 10.8 kilometers to miles using 1 km = 1.6 miles.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class KmToMilesFixed {
    public static void main(String[] args) {
        double kilometers = 10.8;
        double milesPerKm = 1.6;
        double miles = kilometers * milesPerKm;

        System.out.println("The distance " + kilometers + " km in miles is " + miles);
    }
}
