package com.capgemini.training.methods.level3;

import java.util.Arrays;

/**
 * Generates ten 6-digit OTPs using Math.random() and verifies uniqueness.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class OTPGenerator {
    public static int generateOTP() {
        return (int) (Math.random() * 900000) + 100000;
    }

    public static boolean areOTPsUnique(int[] otps) {
        for (int i = 0; i < otps.length; i++) {
            for (int j = i + 1; j < otps.length; j++) {
                if (otps[i] == otps[j]) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] otps = new int[10];
        for (int i = 0; i < otps.length; i++) {
            otps[i] = generateOTP();
        }

        System.out.println("Generated OTPs: " + Arrays.toString(otps));
        System.out.println("All OTPs unique: " + areOTPsUnique(otps));
    }
}
