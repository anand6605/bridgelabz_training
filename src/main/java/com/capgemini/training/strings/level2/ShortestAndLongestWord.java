package com.capgemini.training.strings.level2;

import java.util.Scanner;

/**
 * Splits text into words and finds the shortest and longest words using a 2D array.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class ShortestAndLongestWord {
    public static int[] findShortestAndLongest(String[][] wordTable) {
        int minIdx = 0;
        int maxIdx = 0;
        for (int i = 1; i < wordTable.length; i++) {
            int len = Integer.parseInt(wordTable[i][1]);
            if (len < Integer.parseInt(wordTable[minIdx][1])) {
                minIdx = i;
            }
            if (len > Integer.parseInt(wordTable[maxIdx][1])) {
                maxIdx = i;
            }
        }
        return new int[]{minIdx, maxIdx};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String text = input.nextLine();

        String[] words = CustomStringSplit.splitText(text);
        String[][] table = WordsWithLength2D.mapWordsAndLengths(words);
        int[] indices = findShortestAndLongest(table);

        System.out.println("Shortest word: " + table[indices[0]][0] + " (" + table[indices[0]][1] + ")");
        System.out.println("Longest word: " + table[indices[1]][0] + " (" + table[indices[1]][1] + ")");

        input.close();
    }
}
