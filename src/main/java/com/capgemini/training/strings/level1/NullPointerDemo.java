package com.capgemini.training.strings.level1;

/**
 * Demonstrates generating and handling NullPointerException.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class NullPointerDemo {
    public static void generateException() {
        String text = null;
        System.out.println(text.length());
    }

    public static void handleException() {
        String text = null;
        try {
            System.out.println(text.length());
        } catch (NullPointerException e) {
            System.out.println("Caught NullPointerException: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // Call handleException() after observing generateException() if needed:
        try {
            generateException();
        } catch (NullPointerException e) {
            System.out.println("generateException() threw: " + e);
        }
        handleException();
    }
}
