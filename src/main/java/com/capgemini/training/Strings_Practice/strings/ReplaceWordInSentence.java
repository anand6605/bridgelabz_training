package com.capgemini.training.builtin_functions.strings;

import java.util.Scanner;

/**
 * Replaces a given word with another word in a sentence using a custom replaceWord method.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class ReplaceWordInSentence {
    public static String replaceWord(String sentence, String oldWord, String newWord) {
        String[] words = sentence.split(" ");
        for (int i = 0; i < words.length; i++) {
            if (words[i].equals(oldWord)) {
                words[i] = newWord;
            }
        }
        return String.join(" ", words);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = input.nextLine();
        System.out.print("Enter word to replace: ");
        String oldWord = input.next();
        System.out.print("Enter replacement word: ");
        String newWord = input.next();

        System.out.println("Updated sentence: " + replaceWord(sentence, oldWord, newWord));

        input.close();
    }
}
