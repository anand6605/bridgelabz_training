package com.capgemini.training.builtin_functions.strings;

import java.util.Scanner;

/**
 * Finds and returns the longest word in a given sentence.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class LongestWordInSentence {
    public static String findLongestWord(String sentence) {
        String[] words = sentence.trim().split("\\s+");
        String longest = "";
        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = input.nextLine();

        System.out.println("Longest word: " + findLongestWord(sentence));

        input.close();
    }
}
