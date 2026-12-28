package com.capgemini.training.programmingelement.level1;

/**
 * Finds Harry's age in 2024 given birth year 2000.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class HarryAge {
    public static void main(String[] args) {
        int birthYear = 2000;
        int currentYear = 2024;
        int age = currentYear - birthYear;

        System.out.println("Harry's age in " + currentYear + " is " + age);
    }
}
