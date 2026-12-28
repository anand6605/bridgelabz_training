package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Finds the area of a triangle in square inches and square centimeters.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class TriangleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter base of the triangle (in inches): ");
        double base = input.nextDouble();

        System.out.print("Enter height of the triangle (in inches): ");
        double height = input.nextDouble();

        double areaSqInches = 0.5 * base * height;
        double areaSqCm = areaSqInches * (2.54 * 2.54);

        System.out.println(
            "The area of the triangle in square inches is " + areaSqInches
            + " and in square centimeters is " + areaSqCm
        );
        input.close();
    }
}
