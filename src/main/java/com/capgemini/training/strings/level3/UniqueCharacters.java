package com.capgemini.training.strings.level3;

import java.util.Arrays;
import java.util.Scanner;

/**
 * Finds unique characters in a string using charAt() and nested loops.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class UniqueCharacters {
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

    public static char[] findUniqueCharacters(String text) {
        int len = findLength(text);
        char[] temp = new char[len];
        int uniqueCount = 0;

        for (int i = 0; i < len; i++) {
            char current = text.charAt(i);
            boolean isUnique = true;
            for (int j = 0; j < i; j++) {
                if (text.charAt(j) == current) {
                    isUnique = false;
                    break;
                }
            }
            if (isUnique) {
                temp[uniqueCount++] = current;
            }
        }

        return Arrays.copyOf(temp, uniqueCount);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = input.nextLine();

        char[] unique = findUniqueCharacters(text);
        System.out.println("Unique characters: " + Arrays.toString(unique));

        input.close();
    }
}
