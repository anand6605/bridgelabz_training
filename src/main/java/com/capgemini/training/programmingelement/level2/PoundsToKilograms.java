package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Converts weight from pounds to kilograms using 1 pound = 2.2 kg.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class PoundsToKilograms {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter weight in pounds: ");
        double weightPounds = input.nextDouble();
        double weightKg = weightPounds * 2.2;

        System.out.println("The weight of the person in pound is " + weightPounds + " and in kg is " + weightKg);
        input.close();
    }
}
