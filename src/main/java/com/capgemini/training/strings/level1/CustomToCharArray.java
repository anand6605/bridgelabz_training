package com.capgemini.training.strings.level1;

import java.util.Arrays;
import java.util.Scanner;

/**
 * Returns characters of a string without using toCharArray() and compares with the built-in method.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class CustomToCharArray {
    public static char[] getCharacters(String text) {
        char[] chars = new char[text.length()];
        for (int i = 0; i < text.length(); i++) {
            chars[i] = text.charAt(i);
        }
        return chars;
    }

    public static boolean compareCharArrays(char[] first, char[] second) {
        if (first.length != second.length) {
            return false;
        }
        for (int i = 0; i < first.length; i++) {
            if (first[i] != second[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = input.next();

        char[] customArray = getCharacters(text);
        char[] builtInArray = text.toCharArray();

        System.out.println("Custom char array: " + Arrays.toString(customArray));
        System.out.println("Built-in char array: " + Arrays.toString(builtInArray));
        System.out.println("Arrays are equal: " + compareCharArrays(customArray, builtInArray));

        input.close();
    }
}
