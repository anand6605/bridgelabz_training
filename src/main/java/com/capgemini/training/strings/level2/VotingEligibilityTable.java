package com.capgemini.training.strings.level2;

import java.util.Scanner;

/**
 * Generates random 2-digit ages for n students and displays voting eligibility in a 2D array table.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class VotingEligibilityTable {
    public static int[] generateAges(int count) {
        int[] ages = new int[count];
        for (int i = 0; i < count; i++) {
            ages[i] = 10 + (int) (Math.random() * 90);
        }
        return ages;
    }

    public static String[][] checkEligibility(int[] ages) {
        String[][] table = new String[ages.length][2];
        for (int i = 0; i < ages.length; i++) {
            table[i][0] = String.valueOf(ages[i]);
            boolean canVote = ages[i] >= 0 && ages[i] >= 18;
            table[i][1] = String.valueOf(canVote);
        }
        return table;
    }

    public static void displayTable(String[][] table) {
        System.out.println("Age	Can Vote");
        for (String[] row : table) {
            System.out.println(row[0] + "	" + row[1]);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int count = input.nextInt();

        int[] ages = generateAges(count);
        String[][] table = checkEligibility(ages);
        displayTable(table);

        input.close();
    }
}
