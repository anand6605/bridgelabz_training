package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Calculates discounted amount and final fee from user inputs.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class UniversityFeeDiscountInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter student fee (INR): ");
        double fee = input.nextDouble();

        System.out.print("Enter university discount percent: ");
        double discountPercent = input.nextDouble();

        double discount = (fee * discountPercent) / 100.0;
        double finalFee = fee - discount;

        System.out.println(
            "The discount amount is INR " + discount
            + " and final discounted fee is INR " + finalFee
        );
        input.close();
    }
}
