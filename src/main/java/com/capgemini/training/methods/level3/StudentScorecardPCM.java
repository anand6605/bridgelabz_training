package com.capgemini.training.methods.level3;

import java.util.Scanner;

/**
 * Generates random 2-digit PCM scores for students and displays total, average, and percentage.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class StudentScorecardPCM {
    public static int[][] generateScores(int numStudents) {
        int[][] scores = new int[numStudents][3]; // [Physics, Chemistry, Math]
        for (int i = 0; i < numStudents; i++) {
            for (int j = 0; j < 3; j++) {
                scores[i][j] = 10 + (int) (Math.random() * 90);
            }
        }
        return scores;
    }

    public static double[][] calculateResults(int[][] scores) {
        double[][] results = new double[scores.length][3]; // [total, average, percentage]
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

    public static void displayScorecard(int[][] scores, double[][] results) {
        System.out.println("Student	Physics	Chem	Math	Total	Avg	Percentage");
        for (int i = 0; i < scores.length; i++) {
            System.out.println((i + 1) + "	" + scores[i][0] + "	" + scores[i][1] + "	" + scores[i][2]
                    + "	" + results[i][0] + "	" + results[i][1] + "	" + results[i][2] + "%");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int numStudents = input.nextInt();

        int[][] scores = generateScores(numStudents);
        double[][] results = calculateResults(scores);
        displayScorecard(scores, results);

        input.close();
    }
}
