package com.capgemini.training.builtin_functions.strings;

import java.util.Scanner;

/**
 * Finds the most frequent character in a given string.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class MostFrequentCharacter {
    public static char findMostFrequentChar(String text) {
        int[] freq = new int[256];
        for (int i = 0; i < text.length(); i++) {
            freq[text.charAt(i)]++;
        }

        int maxCount = -1;
        char mostFrequent = '\0';
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (freq[ch] > maxCount) {
                maxCount = freq[ch];
                mostFrequent = ch;
            }
        }
        return mostFrequent;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = input.nextLine();

        if (text.isEmpty()) {
            System.out.println("String is empty.");
        } else {
            System.out.println("Most Frequent Character: '" + findMostFrequentChar(text) + "'");
        }

        input.close();
    }
}
