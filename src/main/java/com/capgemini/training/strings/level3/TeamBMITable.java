package com.capgemini.training.strings.level3;

import java.util.Scanner;

/**
 * Calculates BMI and status for a team of 10 members and returns a 2D String summary table.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class TeamBMITable {
    public static String[] computeBMIAndStatus(double weightKg, double heightCm) {
        double heightM = heightCm / 100.0;
        double bmi = weightKg / (heightM * heightM);
        String status;
        if (bmi <= 18.4) status = "Underweight";
        else if (bmi <= 24.9) status = "Normal";
        else if (bmi <= 39.9) status = "Overweight";
        else status = "Obese";
        return new String[]{String.format("%.2f", bmi), status};
    }

    public static String[][] buildBMITable(double[][] data) {
        String[][] table = new String[data.length][4];
        for (int i = 0; i < data.length; i++) {
            String[] res = computeBMIAndStatus(data[i][0], data[i][1]);
            table[i][0] = String.format("%.2f", data[i][1]);
            table[i][1] = String.format("%.2f", data[i][0]);
            table[i][2] = res[0];
            table[i][3] = res[1];
        }
        return table;
    }

    public static void displayTable(String[][] table) {
        System.out.println("Person	Height(cm)	Weight(kg)	BMI	Status");
        for (int i = 0; i < table.length; i++) {
            System.out.println((i + 1) + "	" + table[i][0] + "		" + table[i][1]
                    + "		" + table[i][2] + "	" + table[i][3]);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[][] data = new double[10][2];

        for (int i = 0; i < 10; i++) {
            System.out.print("Person " + (i + 1) + " weight (kg): ");
            data[i][0] = input.nextDouble();
            System.out.print("Person " + (i + 1) + " height (cm): ");
            data[i][1] = input.nextDouble();
        }

        String[][] table = buildBMITable(data);
        displayTable(table);

        input.close();
    }
}
