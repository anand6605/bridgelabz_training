package com.capgemini.training.methods.level1;

import java.util.Scanner;

/**
 * Calculates sine, cosine, and tangent of an angle given in degrees.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class TrigonometricFunctions {
    public double[] calculateTrigonometricFunctions(double angle) {
        double radians = Math.toRadians(angle);
        return new double[]{Math.sin(radians), Math.cos(radians), Math.tan(radians)};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        TrigonometricFunctions trig = new TrigonometricFunctions();

        System.out.print("Enter angle in degrees: ");
        double angle = input.nextDouble();

        double[] results = trig.calculateTrigonometricFunctions(angle);
        System.out.println("sin(" + angle + ") = " + results[0]);
        System.out.println("cos(" + angle + ") = " + results[1]);
        System.out.println("tan(" + angle + ") = " + results[2]);

        input.close();
    }
}
