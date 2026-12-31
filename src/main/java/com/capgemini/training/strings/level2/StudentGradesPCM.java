package com.capgemini.training.strings.level2;

import java.util.Scanner;

/**
 * Generates random 2-digit PCM scores for students and displays total, average, percentage, and grade.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class StudentGradesPCM {
    public static int[][] generateScores(int count) {
        int[][] scores = new int[count][3];
        for (int i = 0; i < count; i++) {
            for (int j = 0; j < 3; j++) {
                scores[i][j] = 10 + (int) (Math.random() * 90);
            }
        }
        return scores;
    }

    public static double[][] calculateResults(int[][] scores) {
        double[][] results = new double[scores.length][3];
        for (int i = 0; i < scores.length; i++) {
            double total = scores[i][0] + scores[i][1] + scores[i][2];
            double avg = Math.round((total / 3.0) * 100.0) / 100.0;
            double pct = Math.round((total / 300.0) * 10000.0) / 100.0;
            results[i][0] = total;
            results[i][1] = avg;
            results[i][2] = pct;
        }
        return results;
    }

    public static String[] calculateGrades(double[][] results) {
        String[] grades = new String[results.length];
        for (int i = 0; i < results.length; i++) {
            double pct = results[i][2];
            if (pct >= 80) grades[i] = "A";
            else if (pct >= 70) grades[i] = "B";
            else if (pct >= 60) grades[i] = "C";
            else if (pct >= 50) grades[i] = "D";
            else if (pct >= 40) grades[i] = "E";
            else grades[i] = "R";
        }
        return grades;
    }

    public static void displayScorecard(int[][] scores, double[][] results, String[] grades) {
        System.out.println("Student	Phy	Chem	Math	Total	Avg	Pct	Grade");
        for (int i = 0; i < scores.length; i++) {
            System.out.println((i + 1) + "	" + scores[i][0] + "	" + scores[i][1] + "	" + scores[i][2]
                    + "	" + results[i][0] + "	" + results[i][1] + "	" + results[i][2] + "%	" + grades[i]);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int count = input.nextInt();

        int[][] scores = generateScores(count);
        double[][] results = calculateResults(scores);
        String[] grades = calculateGrades(results);
        displayScorecard(scores, results, grades);

        input.close();
    }
}
