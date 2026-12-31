package com.capgemini.training.strings.level3;

import java.util.Scanner;

/**
 * Finds character frequencies using nested loops and toCharArray().
 *
 * @author Anand
 * @since 31-12-2026
 */
public class CharFrequencyNestedLoops {
    public static String[] findFrequencies(String text) {
        char[] chars = text.toCharArray();
        int[] freq = new int[chars.length];

        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == '0') continue;
            freq[i] = 1;
            for (int j = i + 1; j < chars.length; j++) {
                if (chars[i] == chars[j]) {
                    freq[i]++;
                    chars[j] = '0';
                }
            }
        }

        int count = 0;
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] != '0' && freq[i] > 0) count++;
        }

        String[] result = new String[count];
        int idx = 0;
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] != '0' && freq[i] > 0) {
                result[idx++] = chars[i] + " : " + freq[i];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = input.nextLine();

        for (String entry : findFrequencies(text)) {
            System.out.println(entry);
        }

        input.close();
    }
}
