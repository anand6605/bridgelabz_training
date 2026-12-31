package com.capgemini.training.strings.level3;

import java.util.Scanner;

/**
 * Finds character frequencies using uniqueCharacters() and an ASCII frequency array.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class CharFrequencyUnique {
    public static String[][] findFrequencies(String text) {
        int[] freq = new int[256];
        for (int i = 0; i < text.length(); i++) {
            freq[text.charAt(i)]++;
        }

        char[] unique = UniqueCharacters.findUniqueCharacters(text);
        String[][] result = new String[unique.length][2];
        for (int i = 0; i < unique.length; i++) {
            result[i][0] = String.valueOf(unique[i]);
            result[i][1] = String.valueOf(freq[unique[i]]);
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = input.nextLine();

        String[][] result = findFrequencies(text);
        System.out.println("Char	Frequency");
        for (String[] row : result) {
            System.out.println(row[0] + "	" + row[1]);
        }

        input.close();
    }
}
