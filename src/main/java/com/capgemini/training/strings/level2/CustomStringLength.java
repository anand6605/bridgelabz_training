package com.capgemini.training.strings.level2;

import java.util.Scanner;

/**
 * Finds the length of a string without using length() by catching StringIndexOutOfBoundsException.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class CustomStringLength {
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

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String text = input.next();

        System.out.println("Custom length: " + findLength(text));
        System.out.println("Built-in length(): " + text.length());

        input.close();
    }
}
