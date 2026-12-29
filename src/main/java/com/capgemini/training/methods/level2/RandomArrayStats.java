package com.capgemini.training.methods.level2;

import java.util.Arrays;

/**
 * Generates five 4-digit random numbers and finds their average, min, and max.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class RandomArrayStats {
    public int[] generate4DigitRandomArray(int size) {
        int[] numbers = new int[size];
        for (int i = 0; i < size; i++) {
            numbers[i] = (int) (Math.random() * 9000) + 1000;
        }
        return numbers;
    }

    public double[] findAverageMinMax(int[] numbers) {
        int min = numbers[0];
        int max = numbers[0];
        double sum = 0;

        for (int n : numbers) {
            sum += n;
            min = Math.min(min, n);
            max = Math.max(max, n);
        }

        return new double[]{sum / numbers.length, min, max};
    }

    public static void main(String[] args) {
        RandomArrayStats stats = new RandomArrayStats();
        int[] numbers = stats.generate4DigitRandomArray(5);
        double[] results = stats.findAverageMinMax(numbers);

        System.out.println("Generated numbers: " + Arrays.toString(numbers));
        System.out.println("Average: " + results[0]);
        System.out.println("Min: " + results[1]);
        System.out.println("Max: " + results[2]);
    }
}
