package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Calculates Body Mass Index (BMI) and determines weight status.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class BMICalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter weight in kg: ");
        double weight = input.nextDouble();
        System.out.print("Enter height in cm: ");
        double heightCm = input.nextDouble();

        double heightMeters = heightCm / 100.0;
        double bmi = weight / (heightMeters * heightMeters);

        String status;
        if (bmi <= 18.4) {
            status = "Underweight";
        } else if (bmi <= 24.9) {
            status = "Normal";
        } else if (bmi <= 39.9) {
            status = "Overweight";
        } else {
            status = "Obese";
        }

        System.out.println("BMI: " + bmi);
        System.out.println("Weight Status: " + status);

        input.close();
    }
}
