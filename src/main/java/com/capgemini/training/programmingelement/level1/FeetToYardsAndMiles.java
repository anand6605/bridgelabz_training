package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Converts a distance in feet to yards and miles.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class FeetToYardsAndMiles {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter distance in feet: ");
        double distanceInFeet = input.nextDouble();

        double yards = distanceInFeet / 3.0;
        double miles = yards / 1760.0;

        System.out.println(
            "The distance in yards is " + yards + " and in miles is " + miles
            + " for " + distanceInFeet + " feet"
        );
        input.close();
    }
}
