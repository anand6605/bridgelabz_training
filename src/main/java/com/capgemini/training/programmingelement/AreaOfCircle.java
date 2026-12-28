package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates the area of a circle given its radius.
 *
 * @author Anand
 * @since 28-12-2026
 */
public class AreaOfCircle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the radius of the circle: ");
        double radius = scanner.nextDouble();

        double area = Math.PI * radius * radius;
        System.out.println("Area of the circle = " + area);

        scanner.close();
    }
}
