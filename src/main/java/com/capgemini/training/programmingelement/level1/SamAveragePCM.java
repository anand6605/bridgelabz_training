package com.capgemini.training.programmingelement.level1;

/**
 * Finds Sam's average percent mark in Maths, Physics, and Chemistry.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class SamAveragePCM {
    public static void main(String[] args) {
        double mathsMark = 94;
        double physicsMark = 95;
        double chemistryMark = 96;
        double averageMark = (mathsMark + physicsMark + chemistryMark) / 3.0;

        System.out.println("Sam's average mark in PCM is " + averageMark);
    }
}
