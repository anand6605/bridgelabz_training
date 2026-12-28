package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates the perimeter of a rectangle given its length and width.
 *
 * @author Anand
 * @since 28-12-2026
 */
public class PerimeterOfRectangle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the length of the rectangle: ");
        double length = scanner.nextDouble();

        System.out.print("Enter the width of the rectangle: ");
        double width = scanner.nextDouble();

        double perimeter = 2.0 * (length + width);
        System.out.println("Perimeter of the rectangle = " + perimeter);

        scanner.close();
    }
}
