package com.capgemini.training.strings.level2;

import java.util.Scanner;

/**
 * Splits text into words and displays each word alongside its length in a 2D array table.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class WordsWithLength2D {
    public static int findLength(String text) {
        int count = 0;
        while (true) {
            try {
                text.charAt(count);
                count++;
            } catch (StringIndexOutOfBoundsException e) {
                return count;
            }
        }
    }

    public static String[] splitWords(String text) {
        return CustomStringSplit.splitText(text);
    }

    public static String[][] mapWordsAndLengths(String[] words) {
        String[][] table = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            table[i][0] = words[i];
            table[i][1] = String.valueOf(findLength(words[i]));
        }
        return table;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String text = input.nextLine();

        String[] words = splitWords(text);
        String[][] table = mapWordsAndLengths(words);

        System.out.println("Word	Length");
        for (String[] row : table) {
            System.out.println(row[0] + "	" + Integer.parseInt(row[1]));
        }

        input.close();
    }
}
