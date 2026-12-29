package com.capgemini.training.methods.level1;

import java.util.Scanner;

/**
 * Finds the maximum number of handshakes among N students using a method.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class MaximumHandshakes {
    public static int calculateHandshakes(int numberOfStudents) {
        return (numberOfStudents * (numberOfStudents - 1)) / 2;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        int maxHandshakes = calculateHandshakes(numberOfStudents);
        System.out.println("The maximum number of possible handshakes is " + maxHandshakes);

        input.close();
    }
}
