package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Finds the side of a square given its perimeter.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class SquareSideFromPerimeter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter perimeter of the square: ");
        double perimeter = input.nextDouble();
        double side = perimeter / 4.0;

        System.out.println("The length of the side is " + side + " whose perimeter is " + perimeter);
        input.close();
    }
}
