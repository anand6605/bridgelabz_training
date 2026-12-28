package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Finds the maximum number of handshakes among N students.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class MaximumHandshakes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        int maxHandshakes = (numberOfStudents * (numberOfStudents - 1)) / 2;

        System.out.println("The maximum number of possible handshakes is " + maxHandshakes);
        input.close();
    }
}
