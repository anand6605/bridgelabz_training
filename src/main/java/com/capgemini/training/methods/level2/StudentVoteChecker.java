package com.capgemini.training.methods.level2;

import java.util.Scanner;

/**
 * Checks voting eligibility for 10 students using canStudentVote(int age).
 *
 * @author Anand
 * @since 29-12-2026
 */
public class StudentVoteChecker {
    public boolean canStudentVote(int age) {
        if (age < 0) {
            return false;
        }
        return age >= 18;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        StudentVoteChecker checker = new StudentVoteChecker();
        int[] ages = new int[10];

        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            ages[i] = input.nextInt();
            boolean eligible = checker.canStudentVote(ages[i]);
            System.out.println("Student " + (i + 1) + " can vote: " + eligible);
        }

        input.close();
    }
}
