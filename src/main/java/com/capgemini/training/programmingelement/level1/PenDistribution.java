package com.capgemini.training.programmingelement.level1;

/**
 * Divides 14 pens equally among 3 students and finds remaining pens.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class PenDistribution {
    public static void main(String[] args) {
        int totalPens = 14;
        int totalStudents = 3;
        int pensPerStudent = totalPens / totalStudents;
        int remainingPens = totalPens % totalStudents;

        System.out.println(
            "The Pen Per Student is " + pensPerStudent
            + " and the remaining pen not distributed is " + remainingPens
        );
    }
}
