package com.capgemini.training.programmingelement.level1;

/**
 * Calculates discounted amount and final fee for a fixed fee of INR 125000 and 10% discount.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class UniversityFeeDiscountFixed {
    public static void main(String[] args) {
        double fee = 125000;
        double discountPercent = 10;
        double discount = (fee * discountPercent) / 100.0;
        double finalFee = fee - discount;

        System.out.println(
            "The discount amount is INR " + discount
            + " and final discounted fee is INR " + finalFee
        );
    }
}
