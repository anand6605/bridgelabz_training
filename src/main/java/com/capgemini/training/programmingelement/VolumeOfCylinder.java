package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates the volume of a cylinder given its radius and height.
 *
 * @author Anand
 * @since 28-12-2026
 */
public class VolumeOfCylinder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the radius of the cylinder: ");
        double radius = scanner.nextDouble();

        System.out.print("Enter the height of the cylinder: ");
        double height = scanner.nextDouble();

        double volume = Math.PI * radius * radius * height;
        System.out.println("Volume of the cylinder = " + volume);

        scanner.close();
    }
}
