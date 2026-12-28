package com.capgemini.training.programmingelement.level1;

/**
 * Calculates profit and profit percentage based on fixed cost and selling price.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class ProfitAndLoss {
    public static void main(String[] args) {
        double costPrice = 129;
        double sellingPrice = 191;
        double profit = sellingPrice - costPrice;
        double profitPercentage = (profit / costPrice) * 100.0;

        System.out.println(
            "The Cost Price is INR " + costPrice + " and Selling Price is INR " + sellingPrice
            + "
The Profit is INR " + profit + " and the Profit Percentage is " + profitPercentage
        );
    }
}
