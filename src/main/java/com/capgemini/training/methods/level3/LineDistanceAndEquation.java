package com.capgemini.training.methods.level3;

import java.util.Scanner;

/**
 * Computes Euclidean distance and line equation (slope and y-intercept) for two points.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class LineDistanceAndEquation {
    public static double calculateDistance(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }

    public static double[] findLineEquation(double x1, double y1, double x2, double y2) {
        double m = (y2 - y1) / (x2 - x1);
        double b = y1 - m * x1;
        return new double[]{m, b};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter x1 y1: ");
        double x1 = input.nextDouble();
        double y1 = input.nextDouble();
        System.out.print("Enter x2 y2: ");
        double x2 = input.nextDouble();
        double y2 = input.nextDouble();

        System.out.println("Euclidean Distance: " + calculateDistance(x1, y1, x2, y2));
        if (x2 != x1) {
            double[] eq = findLineEquation(x1, y1, x2, y2);
            System.out.println("Line Equation: y = " + eq[0] + "x + " + eq[1]);
        } else {
            System.out.println("Vertical line: x = " + x1);
        }

        input.close();
    }
}
