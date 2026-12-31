package com.capgemini.training.strings.level2;

import java.util.Scanner;

/**
 * Displays each character in a string along with its classification (Vowel, Consonant, Not a Letter).
 *
 * @author Anand
 * @since 31-12-2026
 */
public class VowelConsonantTable {
    public static String[][] classifyText(String text) {
        String[][] table = new String[text.length()][2];
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            table[i][0] = String.valueOf(ch);
            table[i][1] = VowelConsonantCount.classifyChar(ch);
        }
        return table;
    }

    public static void displayTable(String[][] table) {
        System.out.println("Character	Type");
        for (String[] row : table) {
            System.out.println(row[0] + "		" + row[1]);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = input.nextLine();

        String[][] table = classifyText(text);
        displayTable(table);

        input.close();
    }
}
